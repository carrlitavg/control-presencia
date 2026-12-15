package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ClockingDay;
import software.ulpgc.controlpresencia.compliance.architecture.domain.IncidentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.compliance.architecture.ports.AssignmentClient;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ClockingClient;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.timechange.architecture.domain.WorkTimeCalculator;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class ViewDailyReportUseCase {
    private final ClockingClient clockingClient;
    private final AssignmentClient assignmentClient;
    private final ScheduleClient scheduleClient;
    private final List<IncidentRule> rules;
    private final WorkTimeCalculator calculator = new WorkTimeCalculator();

    public ViewDailyReportUseCase(ClockingClient clockingClient, AssignmentClient assignmentClient, ScheduleClient scheduleClient, List<IncidentRule> rules) {
        this.clockingClient = clockingClient;
        this.assignmentClient = assignmentClient;
        this.scheduleClient = scheduleClient;
        this.rules = rules;
    }

    public DailyReport execute(String employeeId, LocalDate date, ZoneId zone) {
        return reportOf(employeeId, date, plannedPeriodsOf(employeeId, date, zone), clockingDayOf(employeeId, date));
    }

    private List<PlannedPeriod> plannedPeriodsOf(String employeeId, LocalDate date, ZoneId zone) {
        return scheduleClient.plannedPeriodsOf(assignmentClient.scheduleIdOf(employeeId, date), date, zone);
    }

    private ClockingDay clockingDayOf(String employeeId, LocalDate date) {
        return ClockingDay.of(date, clockingClient.historyOf(employeeId));
    }

    private DailyReport reportOf(String employeeId, LocalDate date, List<PlannedPeriod> planned, ClockingDay day) {
        return new DailyReport(employeeId, date, incidentsOf(planned, day), calculator.total(day.workPeriods()),
                calculator.balance(planned, day.workPeriods()), calculator.timeChange(planned));
    }

    private List<Incident> incidentsOf(List<PlannedPeriod> planned, ClockingDay day) {
        return rules.stream()
                .filter(rule -> rule.detects(planned, day))
                .map(IncidentRule::incident)
                .toList();
    }
}
