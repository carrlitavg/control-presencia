package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllPeriodReportsUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);

    @Test
    void should_give_reports_of_every_employee_for_every_day() {
        List<DailyReport> reports = new ViewAllPeriodReportsUseCase(ViewAllDailyReportsUseCaseTest.useCase(List.of("e1", "e2"), Set.of("e1", "e2")))
                .execute(MONDAY, MONDAY.plusDays(1), MADRID);
        assertEquals(List.of("e1", "e2", "e1", "e2"), reports.stream().map(DailyReport::employeeId).toList());
        assertEquals(List.of(MONDAY, MONDAY, MONDAY.plusDays(1), MONDAY.plusDays(1)), reports.stream().map(DailyReport::date).toList());
    }
}
