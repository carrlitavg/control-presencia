package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.ports.EmployeeClient;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewAllPeriodReportsUseCase {
    private final EmployeeClient employees;
    private final ViewPeriodReportUseCase periodReport;

    public ViewAllPeriodReportsUseCase(EmployeeClient employees, ViewPeriodReportUseCase periodReport) {
        this.employees = employees;
        this.periodReport = periodReport;
    }

    public List<DailyReport> execute(LocalDate from, LocalDate to, ZoneId zone) {
        return employees.employeeIds().parallelStream()
                .flatMap(employeeId -> periodReport.execute(employeeId, from, to, zone).stream())
                .toList();
    }
}
