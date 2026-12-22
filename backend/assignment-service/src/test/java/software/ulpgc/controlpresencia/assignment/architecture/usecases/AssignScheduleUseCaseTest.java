package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.InvalidPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.OverlappingPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AssignScheduleUseCaseTest {
    private static final LocalDate JANUARY_FIRST = LocalDate.of(2027, 1, 1);
    private static final LocalDate DECEMBER_LAST = LocalDate.of(2027, 12, 31);

    @Test
    void should_save_the_assignment_with_the_returned_id() {
        FakeScheduleAssignmentStore store = new FakeScheduleAssignmentStore();
        String id = useCaseWith(store).execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        assertEquals(new ScheduleAssignment(id, "s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST), store.load(id));
    }

    @Test
    void should_give_different_ids_to_two_assignments() {
        AssignScheduleUseCase useCase = useCaseWith(new FakeScheduleAssignmentStore());
        assertNotEquals(
                useCase.execute("s1", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST),
                useCase.execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_when_the_assignee_already_has_a_schedule_in_that_period() {
        AssignScheduleUseCase useCase = useCaseWith(new FakeScheduleAssignmentStore());
        useCase.execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        assertThrows(OverlappingPeriodException.class, () -> useCase.execute("s1", "e1", AssigneeType.Employee, DECEMBER_LAST, DECEMBER_LAST.plusDays(1)));
    }

    @Test
    void should_accept_a_schedule_that_starts_when_the_other_has_ended() {
        AssignScheduleUseCase useCase = useCaseWith(new FakeScheduleAssignmentStore());
        useCase.execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        assertNotNull(useCase.execute("s1", "e1", AssigneeType.Employee, DECEMBER_LAST.plusDays(1), DECEMBER_LAST.plusYears(1)));
    }

    @Test
    void should_fail_and_save_nothing_when_the_schedule_does_not_exist() {
        FakeScheduleAssignmentStore store = new FakeScheduleAssignmentStore();
        assertThrows(ScheduleNotFoundException.class, () -> useCaseWith(store).execute("nope", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST));
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCaseWith(new FakeScheduleAssignmentStore()).execute("s1", "nobody", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_when_the_team_does_not_exist() {
        assertThrows(TeamNotFoundException.class, () -> useCaseWith(new FakeScheduleAssignmentStore()).execute("s1", "nope", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_not_take_an_employee_as_a_team() {
        assertThrows(TeamNotFoundException.class, () -> useCaseWith(new FakeScheduleAssignmentStore()).execute("s1", "e1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST));
    }

    @Test
    void should_fail_and_save_nothing_when_the_period_ends_before_it_starts() {
        FakeScheduleAssignmentStore store = new FakeScheduleAssignmentStore();
        assertThrows(InvalidPeriodException.class, () -> useCaseWith(store).execute("s1", "e1", AssigneeType.Employee, DECEMBER_LAST, JANUARY_FIRST));
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_accept_a_period_of_a_single_day() {
        assertNotNull(useCaseWith(new FakeScheduleAssignmentStore()).execute("s1", "e1", AssigneeType.Employee, JANUARY_FIRST, JANUARY_FIRST));
    }

    private AssignScheduleUseCase useCaseWith(FakeScheduleAssignmentStore store) {
        return new AssignScheduleUseCase(store, new FakeScheduleClient(Set.of("s1")), new FakeEmployeeClient(Set.of("e1"), Map.of("t1", Set.of("e1"))));
    }
}
