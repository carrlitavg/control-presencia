package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.domain.AbsentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllPeriodReportsUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);

    @Test
    void should_give_every_day_of_every_employee() {
        List<DailyReport> reports = useCase(List.of("e1", "e2"), Set.of("e1", "e2")).execute(MONDAY, MONDAY.plusDays(1), MADRID);
        assertEquals(List.of("e1", "e1", "e2", "e2"), reports.stream().map(DailyReport::employeeId).toList());
        assertEquals(List.of(MONDAY, MONDAY.plusDays(1), MONDAY, MONDAY.plusDays(1)), reports.stream().map(DailyReport::date).toList());
    }

    @Test
    void should_skip_employees_without_schedule() {
        List<DailyReport> reports = useCase(List.of("e1", "e2"), Set.of("e2")).execute(MONDAY, MONDAY, MADRID);
        assertEquals(List.of("e2"), reports.stream().map(DailyReport::employeeId).toList());
    }

    static ViewAllPeriodReportsUseCase useCase(List<String> employees, Set<String> assigned) {
        return new ViewAllPeriodReportsUseCase(new FakeEmployeeClient(employees), new ViewPeriodReportUseCase(new FakeClockingClient(List.of()),
                new ViewDailyReportUseCase(new FakeClockingClient(List.of()), new FakeAssignmentClient(assigned),
                        new FakeScheduleClient("08:00", "15:00"), List.of(new AbsentRule()), Clock.systemUTC())));
    }
}
