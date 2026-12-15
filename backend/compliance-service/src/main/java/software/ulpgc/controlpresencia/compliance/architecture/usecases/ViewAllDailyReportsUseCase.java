package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.ports.EmployeeClient;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewAllDailyReportsUseCase {
    private final EmployeeClient employees;
    private final ViewDailyReportUseCase dailyReport;

    public ViewAllDailyReportsUseCase(EmployeeClient employees, ViewDailyReportUseCase dailyReport) {
        this.employees = employees;
        this.dailyReport = dailyReport;
    }

    public List<DailyReport> execute(LocalDate date, ZoneId zone) {
        return employees.employeeIds().stream()
                .flatMap(employeeId -> reportOf(employeeId, date, zone).stream())
                .toList();
    }

    private List<DailyReport> reportOf(String employeeId, LocalDate date, ZoneId zone) {
        try {
            return List.of(dailyReport.execute(employeeId, date, zone));
        } catch (ScheduleNotAssignedException e) {
            return List.of();
        }
    }
}
