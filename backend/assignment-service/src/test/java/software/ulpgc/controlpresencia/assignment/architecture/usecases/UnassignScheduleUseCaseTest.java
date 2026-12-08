package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UnassignScheduleUseCaseTest {
    @Test
    void should_remove_the_assignment() {
        MemoryStore store = new MemoryStore();
        store.save(new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31)));
        new UnassignScheduleUseCase(store).execute("a1");
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_fail_when_the_assignment_does_not_exist() {
        UnassignScheduleUseCase useCase = new UnassignScheduleUseCase(new MemoryStore());
        assertThrows(ScheduleAssignmentNotFoundException.class, () -> useCase.execute("a1"));
    }

    private static class MemoryStore implements ScheduleAssignmentStore {
        private final Map<String, ScheduleAssignment> assignments = new HashMap<>();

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
        public List<ScheduleAssignment> loadAll() {
            return new ArrayList<>(assignments.values());
        }

        @Override
        public void delete(String id) {
            assignments.remove(id);
        }
    }
}
