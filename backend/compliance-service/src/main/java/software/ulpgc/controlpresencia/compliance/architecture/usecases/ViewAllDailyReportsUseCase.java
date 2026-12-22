package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewAllDailyReportsUseCase {
    private final ViewAllPeriodReportsUseCase allPeriodReports;

    public ViewAllDailyReportsUseCase(ViewAllPeriodReportsUseCase allPeriodReports) {
        this.allPeriodReports = allPeriodReports;
    }

    public List<DailyReport> execute(LocalDate date, ZoneId zone) {
        return allPeriodReports.execute(date, date, zone);
    }
}
