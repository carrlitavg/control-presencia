package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.domain.AbsentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewPeriodReportUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);

    @Test
    void should_give_one_report_per_day_of_the_period() {
        List<DailyReport> reports = useCase(List.of(
                Clocking.in(at(MONDAY, 8)), Clocking.out(at(MONDAY, 15)),
                Clocking.in(at(MONDAY.plusDays(1), 8)), Clocking.out(at(MONDAY.plusDays(1), 15))))
                .execute("e1", MONDAY, MONDAY.plusDays(2), MADRID);
        assertEquals(List.of(MONDAY, MONDAY.plusDays(1), MONDAY.plusDays(2)), reports.stream().map(DailyReport::date).toList());
        assertEquals(List.of(Incident.Absent), reports.getLast().incidents());
    }

    private static ViewPeriodReportUseCase useCase(List<Clocking> history) {
        return new ViewPeriodReportUseCase(new ViewDailyReportUseCase(new FakeClockingClient(history),
                new FakeAssignmentClient(Set.of("e1")), new FakeScheduleClient("08:00", "15:00"), List.of(new AbsentRule())));
    }

    private static ZonedDateTime at(LocalDate date, int hour) {
        return date.atTime(hour, 0).atZone(MADRID);
    }
}
