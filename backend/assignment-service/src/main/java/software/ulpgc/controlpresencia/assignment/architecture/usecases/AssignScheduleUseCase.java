package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.UUID;

public class AssignScheduleUseCase {
    private final ScheduleAssignmentStore store;

    public AssignScheduleUseCase(ScheduleAssignmentStore store) {
        this.store = store;
    }

    public String execute(String scheduleId, String assigneeId, AssigneeType assigneeType, LocalDate since, LocalDate until) {
        ScheduleAssignment assignment = new ScheduleAssignment(UUID.randomUUID().toString(), scheduleId, assigneeId, assigneeType, since, until);
        store.save(assignment);
        return assignment.id();
    }
}
