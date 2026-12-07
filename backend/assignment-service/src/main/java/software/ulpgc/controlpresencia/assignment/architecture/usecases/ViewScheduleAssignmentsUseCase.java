package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.util.List;

public class ViewScheduleAssignmentsUseCase {
    private final ScheduleAssignmentStore store;

    public ViewScheduleAssignmentsUseCase(ScheduleAssignmentStore store) {
        this.store = store;
    }

    public List<ScheduleAssignment> execute(String assigneeId) {
        return store.loadAll().stream()
                .filter(assignment -> assignment.isFor(assigneeId))
                .toList();
    }
}
