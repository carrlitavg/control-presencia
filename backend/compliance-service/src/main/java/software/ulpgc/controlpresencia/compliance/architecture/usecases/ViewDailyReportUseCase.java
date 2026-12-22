package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ClockingDay;
import software.ulpgc.controlpresencia.compliance.architecture.domain.IncidentRule;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.compliance.architecture.ports.AssignmentClient;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ClockingClient;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.timechange.architecture.domain.WorkTimeCalculator;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

public class ViewDailyReportUseCase {
    private final ClockingClient clockingClient;
    private final AssignmentClient assignmentClient;
    private final ScheduleClient scheduleClient;
    private final List<IncidentRule> rules;
    private final Clock clock;
    private final WorkTimeCalculator calculator = new WorkTimeCalculator();

    public ViewDailyReportUseCase(ClockingClient clockingClient, AssignmentClient assignmentClient, ScheduleClient scheduleClient, List<IncidentRule> rules, Clock clock) {
        this.clockingClient = clockingClient;
        this.assignmentClient = assignmentClient;
        this.scheduleClient = scheduleClient;
        this.rules = rules;
        this.clock = clock;
    }

    public DailyReport execute(String employeeId, LocalDate date, ZoneId zone) {
        return execute(employeeId, date, zone, clockingClient.historyOf(employeeId));
    }

    public DailyReport execute(String employeeId, LocalDate date, ZoneId zone, List<Clocking> history) {
        return reportOf(employeeId, date, plannedPeriodsOf(employeeId, date, zone), ClockingDay.of(date, history));
    }

    private List<PlannedPeriod> plannedPeriodsOf(String employeeId, LocalDate date, ZoneId zone) {
        return scheduleClient.plannedPeriodsOf(assignmentClient.scheduleIdOf(employeeId, date), date, zone);
    }

    private DailyReport reportOf(String employeeId, LocalDate date, List<PlannedPeriod> planned, ClockingDay day) {
        return new DailyReport(employeeId, date, day.isClockedIn(), incidentsOf(planned, day), calculator.total(day.workPeriods()),
                calculator.balance(planned, day.workPeriods()), calculator.timeChange(planned));
    }

    private List<Incident> incidentsOf(List<PlannedPeriod> planned, ClockingDay day) {
        return rules.stream()
                .filter(rule -> rule.detects(planned, day, ZonedDateTime.now(clock)))
                .map(IncidentRule::incident)
                .toList();
    }
}
