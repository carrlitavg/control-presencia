package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllScheduleAssignmentsUseCaseTest {
    private static final LocalDate JANUARY_FIRST = LocalDate.of(2027, 1, 1);
    private static final LocalDate DECEMBER_LAST = LocalDate.of(2027, 12, 31);

    @Test
    void should_return_the_assignments_of_employees_and_teams() {
        FakeScheduleAssignmentStore store = new FakeScheduleAssignmentStore();
        ScheduleAssignment ana = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, JANUARY_FIRST, DECEMBER_LAST);
        ScheduleAssignment kitchen = new ScheduleAssignment("a2", "s2", "t1", AssigneeType.Team, JANUARY_FIRST, DECEMBER_LAST);
        store.save(ana);
        store.save(kitchen);
        assertEquals(List.of(ana, kitchen), new ViewAllScheduleAssignmentsUseCase(store).execute());
    }

    @Test
    void should_return_an_empty_list_when_there_are_no_assignments() {
        assertEquals(List.of(), new ViewAllScheduleAssignmentsUseCase(new FakeScheduleAssignmentStore()).execute());
    }
}
