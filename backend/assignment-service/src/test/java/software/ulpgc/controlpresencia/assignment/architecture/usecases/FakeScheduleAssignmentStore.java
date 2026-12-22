package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FakeScheduleAssignmentStore implements ScheduleAssignmentStore {
    private final Map<String, ScheduleAssignment> assignments = new LinkedHashMap<>();

    @Override
    public void save(ScheduleAssignment assignment) {
        assignments.put(assignment.id(), assignment);
    }

    @Override
    public ScheduleAssignment load(String id) {
        if (!assignments.containsKey(id)) {
            throw new ScheduleAssignmentNotFoundException("Schedule assignment not found: " + id);
        }
        return assignments.get(id);
    }

    @Override
    public List<ScheduleAssignment> loadOf(String assigneeId) {
        return assignments.values().stream()
                .filter(assignment -> assignment.assigneeId().equals(assigneeId))
                .toList();
    }

    @Override
    public List<ScheduleAssignment> loadAll() {
        return List.copyOf(assignments.values());
    }

    @Override
    public void delete(String id) {
        assignments.remove(id);
    }
}
