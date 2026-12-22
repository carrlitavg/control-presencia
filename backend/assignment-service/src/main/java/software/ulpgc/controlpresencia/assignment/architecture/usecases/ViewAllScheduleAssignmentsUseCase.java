package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.util.List;

public class ViewAllScheduleAssignmentsUseCase {
    private final ScheduleAssignmentStore store;

    public ViewAllScheduleAssignmentsUseCase(ScheduleAssignmentStore store) {
        this.store = store;
    }

    public List<ScheduleAssignment> execute() {
        return store.loadAll();
    }
}
