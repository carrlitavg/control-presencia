package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

public class UnassignScheduleUseCase {
    private final ScheduleAssignmentStore store;

    public UnassignScheduleUseCase(ScheduleAssignmentStore store) {
        this.store = store;
    }

    public void execute(String id) {
        checkAssignmentExists(id);
        store.delete(id);
    }

    private void checkAssignmentExists(String id) {
        store.load(id);
    }
}
