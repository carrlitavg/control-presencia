package software.ulpgc.controlpresencia.assignment.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleAssignmentTest {
    @Test
    void should_keep_its_data() {
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1));
        assertEquals("a1", assignment.id());
        assertEquals("s1", assignment.scheduleId());
        assertEquals("e1", assignment.assigneeId());
        assertEquals(AssigneeType.Employee, assignment.assigneeType());
        assertEquals(LocalDate.of(2027, 1, 1), assignment.since());
    }

    @Test
    void should_be_equal_to_another_assignment_with_the_same_data() {
        assertEquals(
                new ScheduleAssignment("a1", "s1", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1)),
                new ScheduleAssignment("a1", "s1", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1)));
    }

    @Test
    void should_say_if_it_is_for_an_assignee() {
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1));
        assertTrue(assignment.isFor("e1"));
        assertFalse(assignment.isFor("e2"));
    }
}
