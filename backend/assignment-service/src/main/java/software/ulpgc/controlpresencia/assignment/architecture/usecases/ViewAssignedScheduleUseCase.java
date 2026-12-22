package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.domain.DateOutOfPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public class ViewAssignedScheduleUseCase {
    private final ScheduleAssignmentStore store;
    private final EmployeeClient employees;

    public ViewAssignedScheduleUseCase(ScheduleAssignmentStore store, EmployeeClient employees) {
        this.store = store;
        this.employees = employees;
    }

    public ScheduleAssignment execute(String assigneeId, LocalDate date) {
        return currentOf(assignmentsOf(assigneeId), assigneeId, date);
    }

    private ScheduleAssignment currentOf(List<ScheduleAssignment> assignments, String assigneeId, LocalDate date) {
        if (assignments.isEmpty()) {
            throw new ScheduleNotAssignedException("No schedule assigned to " + assigneeId);
        }
        return assignments.stream()
                .filter(assignment -> assignment.isBetween(date))
                .findFirst()
                .orElseThrow(() -> new DateOutOfPeriodException("No schedule for " + assigneeId + " on " + date));
    }

    private List<ScheduleAssignment> assignmentsOf(String assigneeId) {
        return Stream.concat(store.loadOf(assigneeId).stream(), teamAssignmentsOf(assigneeId).stream()).toList();
    }

    private List<ScheduleAssignment> teamAssignmentsOf(String employeeId) {
        return employees.teamsOf(employeeId).stream()
                .flatMap(teamId -> store.loadOf(teamId).stream())
                .toList();
    }
}
