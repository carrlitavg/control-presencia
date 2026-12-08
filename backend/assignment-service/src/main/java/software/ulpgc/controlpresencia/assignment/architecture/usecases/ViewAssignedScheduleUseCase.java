package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.domain.DateOutOfPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.List;

public class ViewAssignedScheduleUseCase {
    private final ScheduleAssignmentStore store;

    public ViewAssignedScheduleUseCase(ScheduleAssignmentStore store) {
        this.store = store;
    }

    public ScheduleAssignment execute(String assigneeId, LocalDate date) {
        checkHasAssignments(assigneeId);
        return assignmentsOf(assigneeId).stream()
                .filter(assignment -> assignment.isBetween(date))
                .findFirst()
                .orElseThrow(() -> new DateOutOfPeriodException("No schedule for " + assigneeId + " on " + date));
    }

    private void checkHasAssignments(String assigneeId) {
        if (assignmentsOf(assigneeId).isEmpty()) {
            throw new ScheduleNotAssignedException("No schedule assigned to " + assigneeId);
        }
    }

    private List<ScheduleAssignment> assignmentsOf(String assigneeId) {
        return store.loadAll().stream()
                .filter(assignment -> assignment.isFor(assigneeId))
                .toList();
    }
}
