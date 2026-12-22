package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.domain.AbsentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewPeriodReportUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);
    private static final Clock NEXT_YEAR = Clock.fixed(Instant.parse("2027-01-01T00:00:00Z"), ZoneOffset.UTC);

    @Test
    void should_give_one_report_per_day_of_the_period() {
        List<DailyReport> reports = useCase(List.of(
                new Clocking(ClockingType.In, at(MONDAY, 8)), new Clocking(ClockingType.Out, at(MONDAY, 15)),
                new Clocking(ClockingType.In, at(MONDAY.plusDays(1), 8)), new Clocking(ClockingType.Out, at(MONDAY.plusDays(1), 15))))
                .execute("e1", MONDAY, MONDAY.plusDays(2), MADRID);
        assertEquals(List.of(MONDAY, MONDAY.plusDays(1), MONDAY.plusDays(2)), reports.stream().map(DailyReport::date).toList());
        assertEquals(List.of(Incident.Absent), reports.getLast().incidents());
    }

    @Test
    void should_skip_the_days_without_schedule() {
        assertEquals(List.of(), useCase(List.of()).execute("nobody", MONDAY, MONDAY.plusDays(2), MADRID));
    }

    private static ViewPeriodReportUseCase useCase(List<Clocking> history) {
        return new ViewPeriodReportUseCase(new FakeClockingClient(history), new ViewDailyReportUseCase(new FakeClockingClient(history),
                new FakeAssignmentClient(Set.of("e1")), new FakeScheduleClient("08:00", "15:00"), List.of(new AbsentRule()), NEXT_YEAR));
    }

    private static ZonedDateTime at(LocalDate date, int hour) {
        return date.atTime(hour, 0).atZone(MADRID);
    }
}
