package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewPeriodReportUseCase {
    private final ViewDailyReportUseCase dailyReport;

    public ViewPeriodReportUseCase(ViewDailyReportUseCase dailyReport) {
        this.dailyReport = dailyReport;
    }

    public List<DailyReport> execute(String employeeId, LocalDate from, LocalDate to, ZoneId zone) {
        return from.datesUntil(to.plusDays(1))
                .map(date -> dailyReport.execute(employeeId, date, zone))
                .toList();
    }
}
