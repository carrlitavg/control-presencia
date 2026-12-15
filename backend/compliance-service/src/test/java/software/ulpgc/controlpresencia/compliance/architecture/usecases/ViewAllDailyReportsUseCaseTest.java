package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.domain.AbsentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllDailyReportsUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);

    @Test
    void should_give_one_report_per_employee_with_schedule() {
        List<DailyReport> reports = useCase(List.of("e1", "e2"), Set.of("e1", "e2")).execute(MONDAY, MADRID);
        assertEquals(List.of("e1", "e2"), reports.stream().map(DailyReport::employeeId).toList());
    }

    @Test
    void should_skip_employees_without_schedule() {
        List<DailyReport> reports = useCase(List.of("e1", "e2"), Set.of("e2")).execute(MONDAY, MADRID);
        assertEquals(List.of("e2"), reports.stream().map(DailyReport::employeeId).toList());
    }

    @Test
    void should_give_empty_list_when_there_are_no_employees() {
        assertTrue(useCase(List.of(), Set.of()).execute(MONDAY, MADRID).isEmpty());
    }

    static ViewAllDailyReportsUseCase useCase(List<String> employees, Set<String> assigned) {
        return new ViewAllDailyReportsUseCase(new FakeEmployeeClient(employees), new ViewDailyReportUseCase(new FakeClockingClient(List.of()),
                new FakeAssignmentClient(assigned), new FakeScheduleClient("08:00", "15:00"), List.of(new AbsentRule())));
    }
}
