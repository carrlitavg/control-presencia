package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ClockingClient;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Stream;

public class ViewPeriodReportUseCase {
    private final ClockingClient clockingClient;
    private final ViewDailyReportUseCase dailyReport;

    public ViewPeriodReportUseCase(ClockingClient clockingClient, ViewDailyReportUseCase dailyReport) {
        this.clockingClient = clockingClient;
        this.dailyReport = dailyReport;
    }

    public List<DailyReport> execute(String employeeId, LocalDate from, LocalDate to, ZoneId zone) {
        List<Clocking> history = clockingClient.historyOf(employeeId);
        return from.datesUntil(to.plusDays(1))
                .flatMap(date -> reportOf(employeeId, date, zone, history))
                .toList();
    }

    private Stream<DailyReport> reportOf(String employeeId, LocalDate date, ZoneId zone, List<Clocking> history) {
        try {
            return Stream.of(dailyReport.execute(employeeId, date, zone, history));
        } catch (ScheduleNotAssignedException e) {
            return Stream.empty();
        }
    }
}
