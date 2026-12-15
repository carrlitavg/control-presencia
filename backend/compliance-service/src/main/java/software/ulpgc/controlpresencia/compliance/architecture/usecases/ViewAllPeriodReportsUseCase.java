package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewAllPeriodReportsUseCase {
    private final ViewAllDailyReportsUseCase allDailyReports;

    public ViewAllPeriodReportsUseCase(ViewAllDailyReportsUseCase allDailyReports) {
        this.allDailyReports = allDailyReports;
    }

    public List<DailyReport> execute(LocalDate from, LocalDate to, ZoneId zone) {
        return from.datesUntil(to.plusDays(1))
                .flatMap(date -> allDailyReports.execute(date, zone).stream())
                .toList();
    }
}
