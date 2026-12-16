package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.InvalidPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AssignScheduleUseCaseTest {
    private static final LocalDate JANUARY_FIRST = LocalDate.of(2027, 1, 1);
    private static final LocalDate DECEMBER_LAST = LocalDate.of(2027, 12, 31);

    @Test
    void should_save_the_assignment_with_the_returned_id() {
        MemoryStore store = new MemoryStore();
        String id = useCaseWith(store).execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        assertEquals(new ScheduleAssignment(id, "s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST), store.load(id));
    }

    @Test
    void should_give_different_ids_to_two_equal_assignments() {
        AssignScheduleUseCase useCase = useCaseWith(new MemoryStore());
        assertNotEquals(
                useCase.execute("s1", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST),
                useCase.execute("s1", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_and_save_nothing_when_the_schedule_does_not_exist() {
        MemoryStore store = new MemoryStore();
        assertThrows(ScheduleNotFoundException.class, () -> useCaseWith(store).execute("nope", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST));
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCaseWith(new MemoryStore()).execute("s1", "nobody", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_when_the_team_does_not_exist() {
        assertThrows(TeamNotFoundException.class, () -> useCaseWith(new MemoryStore()).execute("s1", "nope", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_not_take_an_employee_as_a_team() {
        assertThrows(TeamNotFoundException.class, () -> useCaseWith(new MemoryStore()).execute("s1", "e1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_and_save_nothing_when_the_period_ends_before_it_starts() {
        MemoryStore store = new MemoryStore();
        assertThrows(InvalidPeriodException.class, () -> useCaseWith(store).execute("s1", "e1", AssigneeType.Employee, DECEMBER_LAST, JANUARY_FIRST));
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_accept_a_period_of_a_single_day() {
        assertNotNull(useCaseWith(new MemoryStore()).execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, JANUARY_FIRST));
    }

    private AssignScheduleUseCase useCaseWith(MemoryStore store) {
        return new AssignScheduleUseCase(store, new FakeScheduleClient(Set.of("s1")), new FakeEmployeeClient(Set.of("e1"), Map.of("t1", Set.of("e1"))));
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
