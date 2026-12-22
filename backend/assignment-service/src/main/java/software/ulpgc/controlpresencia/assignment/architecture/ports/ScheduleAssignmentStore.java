package software.ulpgc.controlpresencia.assignment.architecture.ports;

import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.util.List;

public interface ScheduleAssignmentStore {
    void save(ScheduleAssignment assignment);
    ScheduleAssignment load(String id);
    List<ScheduleAssignment> loadOf(String assigneeId);
    List<ScheduleAssignment> loadAll();
    void delete(String id);
}
