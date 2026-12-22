package software.ulpgc.controlpresencia.assignment.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleAssignmentTest {
    @Test
    void should_keep_its_data() {
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
        assertEquals("a1", assignment.id());
        assertEquals("s1", assignment.scheduleId());
        assertEquals("e1", assignment.assigneeId());
        assertEquals(AssigneeType.Employee, assignment.assigneeType());
        assertEquals(LocalDate.of(2027, 1, 1), assignment.since());
        assertEquals(LocalDate.of(2027, 12, 31), assignment.until());
    }

    @Test
    void should_be_equal_to_another_assignment_with_the_same_data() {
        assertEquals(
                new ScheduleAssignment("a1", "s1", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31)),
                new ScheduleAssignment("a1", "s1", "t1", AssigneeType.Team, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31)));
    }

    @Test
    void should_say_if_it_overlaps_another_period() {
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 3, 31));
        assertTrue(assignment.overlaps(LocalDate.of(2027, 3, 31), LocalDate.of(2027, 6, 30)));
        assertTrue(assignment.overlaps(LocalDate.of(2026, 1, 1), LocalDate.of(2027, 12, 31)));
        assertFalse(assignment.overlaps(LocalDate.of(2027, 4, 1), LocalDate.of(2027, 6, 30)));
        assertFalse(assignment.overlaps(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31)));
    }

    @Test
    void should_say_if_a_date_is_between_since_and_until() {
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 3, 31));
        assertTrue(assignment.isBetween(LocalDate.of(2027, 2, 15)));
        assertTrue(assignment.isBetween(LocalDate.of(2027, 1, 1)));
        assertTrue(assignment.isBetween(LocalDate.of(2027, 3, 31)));
        assertFalse(assignment.isBetween(LocalDate.of(2026, 12, 20)));
        assertFalse(assignment.isBetween(LocalDate.of(2027, 4, 10)));
    }
}
