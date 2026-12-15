package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.domain.DateOutOfPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotAssignedException;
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

class ViewAssignedScheduleUseCaseTest {
    private static final ScheduleAssignment WINTER = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 3, 31));
    private static final ScheduleAssignment SPRING = new ScheduleAssignment("a2", "s2", "e1", AssigneeType.Employee, LocalDate.of(2027, 4, 1), LocalDate.of(2027, 6, 30));

    @Test
    void should_return_the_assignment_that_covers_the_date() {
        ViewAssignedScheduleUseCase useCase = useCaseWith(storeWith(WINTER, SPRING));
        assertEquals(WINTER, useCase.execute("e1", LocalDate.of(2027, 2, 15)));
        assertEquals(SPRING, useCase.execute("e1", LocalDate.of(2027, 5, 10)));
    }

    @Test
    void should_fail_when_the_assignee_has_no_assignments() {
        ViewAssignedScheduleUseCase useCase = useCaseWith(storeWith(WINTER));
        assertThrows(ScheduleNotAssignedException.class, () -> useCase.execute("e2", LocalDate.of(2027, 2, 15)));
    }

    @Test
    void should_fail_when_no_assignment_covers_the_date() {
        ViewAssignedScheduleUseCase useCase = useCaseWith(storeWith(WINTER, SPRING));
        assertThrows(DateOutOfPeriodException.class, () -> useCase.execute("e1", LocalDate.of(2027, 8, 1)));
    }

    @Test
    void should_return_the_team_schedule_when_the_employee_has_none() {
        ScheduleAssignment kitchen = new ScheduleAssignment("a3", "s3", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
        assertEquals(kitchen, useCaseWith(storeWith(kitchen)).execute("e2", LocalDate.of(2027, 2, 15)));
    }

    @Test
    void should_prefer_the_own_schedule_to_the_team_schedule() {
        ScheduleAssignment kitchen = new ScheduleAssignment("a3", "s3", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
        ScheduleAssignment own = new ScheduleAssignment("a4", "s4", "e2", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
        assertEquals(own, useCaseWith(storeWith(kitchen, own)).execute("e2", LocalDate.of(2027, 2, 15)));
    }

    @Test
    void should_fail_when_the_team_schedule_does_not_cover_the_date() {
        ScheduleAssignment kitchen = new ScheduleAssignment("a3", "s3", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 3, 31));
        assertThrows(DateOutOfPeriodException.class, () -> useCaseWith(storeWith(kitchen)).execute("e2", LocalDate.of(2027, 8, 1)));
    }

    private ViewAssignedScheduleUseCase useCaseWith(MemoryStore store) {
        return new ViewAssignedScheduleUseCase(store, new FakeEmployeeClient(Set.of("e1", "e2"), Map.of("t1", Set.of("e2"))));
    }

    private MemoryStore storeWith(ScheduleAssignment... assignments) {
        MemoryStore store = new MemoryStore();
        for (ScheduleAssignment assignment : assignments) {
            store.save(assignment);
        }
        return store;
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
