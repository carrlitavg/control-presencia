package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.InvalidPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.OverlappingPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleClient;

import java.time.LocalDate;
import java.util.UUID;

public class AssignScheduleUseCase {
    private final ScheduleAssignmentStore store;
    private final ScheduleClient schedules;
    private final EmployeeClient employees;

    public AssignScheduleUseCase(ScheduleAssignmentStore store, ScheduleClient schedules, EmployeeClient employees) {
        this.store = store;
        this.schedules = schedules;
        this.employees = employees;
    }

    public String execute(String scheduleId, String assigneeId, AssigneeType assigneeType, LocalDate since, LocalDate until) {
        checkValidPeriod(since, until);
        checkScheduleExists(scheduleId);
        checkAssigneeExists(assigneeId, assigneeType);
        checkNoOverlap(assigneeId, since, until);
        ScheduleAssignment assignment = new ScheduleAssignment(UUID.randomUUID().toString(), scheduleId, assigneeId, assigneeType, since, until);
        store.save(assignment);
        return assignment.id();
    }

    private void checkValidPeriod(LocalDate since, LocalDate until) {
        if (until.isBefore(since)) {
            throw new InvalidPeriodException("Period ends before it starts: " + since + " - " + until);
        }
    }

    private void checkScheduleExists(String scheduleId) {
        if (!schedules.exists(scheduleId)) {
            throw new ScheduleNotFoundException("Schedule not found: " + scheduleId);
        }
    }

    private void checkAssigneeExists(String assigneeId, AssigneeType assigneeType) {
        if (assigneeType == AssigneeType.Team) {
            checkTeamExists(assigneeId);
            return;
        }
        checkEmployeeExists(assigneeId);
    }

    private void checkTeamExists(String teamId) {
        if (!employees.teamExists(teamId)) {
            throw new TeamNotFoundException("Team not found: " + teamId);
        }
    }

    private void checkEmployeeExists(String employeeId) {
        if (!employees.exists(employeeId)) {
            throw new EmployeeNotFoundException("Employee not found: " + employeeId);
        }
    }

    private void checkNoOverlap(String assigneeId, LocalDate since, LocalDate until) {
        if (store.loadOf(assigneeId).stream().anyMatch(assignment -> assignment.overlaps(since, until))) {
            throw new OverlappingPeriodException("There is already a schedule for " + assigneeId + " between " + since + " and " + until);
        }
    }
}
