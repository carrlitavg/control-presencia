package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UnassignScheduleUseCaseTest {
    @Test
    void should_remove_the_assignment() {
        FakeScheduleAssignmentStore store = new FakeScheduleAssignmentStore();
        store.save(new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31)));
        new UnassignScheduleUseCase(store).execute("a1");
        assertEquals(List.of(), store.loadAll());
    }

    @Test
    void should_fail_when_the_assignment_does_not_exist() {
        UnassignScheduleUseCase useCase = new UnassignScheduleUseCase(new FakeScheduleAssignmentStore());
        assertThrows(ScheduleAssignmentNotFoundException.class, () -> useCase.execute("a1"));
    }
}
