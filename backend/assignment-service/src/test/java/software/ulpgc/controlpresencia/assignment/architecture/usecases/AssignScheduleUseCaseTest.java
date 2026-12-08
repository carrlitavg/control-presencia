package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AssignScheduleUseCaseTest {
    private static final LocalDate JANUARY_FIRST = LocalDate.of(2027, 1, 1);
    private static final LocalDate DECEMBER_LAST = LocalDate.of(2027, 12, 31);

    @Test
    void should_save_the_assignment_with_the_returned_id() {
        MemoryStore store = new MemoryStore();
        String id = new AssignScheduleUseCase(store).execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        assertEquals(new ScheduleAssignment(id, "s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST), store.load(id));
    }

    @Test
    void should_give_different_ids_to_two_equal_assignments() {
        AssignScheduleUseCase useCase = new AssignScheduleUseCase(new MemoryStore());
        assertNotEquals(
                useCase.execute("s1", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST),
                useCase.execute("s1", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    private static class MemoryStore implements ScheduleAssignmentStore {
        private final Map<String, ScheduleAssignment> assignments = new HashMap<>();

        @Override
        public void save(ScheduleAssignment assignment) {
            assignments.put(assignment.id(), assignment);
        }

        @Override
        public ScheduleAssignment load(String id) {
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
