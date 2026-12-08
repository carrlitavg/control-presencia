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

class ViewScheduleAssignmentsUseCaseTest {
    private static final LocalDate JANUARY_FIRST = LocalDate.of(2027, 1, 1);
    private static final LocalDate DECEMBER_LAST = LocalDate.of(2027, 12, 31);

    @Test
    void should_return_only_the_assignments_of_the_assignee() {
        MemoryStore store = new MemoryStore();
        ScheduleAssignment ana = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        ScheduleAssignment kitchen = new ScheduleAssignment("a2", "s2", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST);
        store.save(ana);
        store.save(kitchen);
        assertEquals(List.of(ana), new ViewScheduleAssignmentsUseCase(store).execute("e1"));
    }

    @Test
    void should_return_an_empty_list_when_the_assignee_has_no_assignments() {
        assertEquals(List.of(), new ViewScheduleAssignmentsUseCase(new MemoryStore()).execute("e1"));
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
