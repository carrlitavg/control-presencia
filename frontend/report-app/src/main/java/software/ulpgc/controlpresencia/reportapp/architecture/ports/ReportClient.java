package software.ulpgc.controlpresencia.reportapp.architecture.ports;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public interface ReportClient {
    List<DailyReport> dailyReports(LocalDate date, ZoneId zone);
    List<DailyReport> reportsOf(String employeeId, LocalDate from, LocalDate to, ZoneId zone);

    List<DailyReport> reportsOfEveryone(LocalDate from, LocalDate to, ZoneId zone);
}
