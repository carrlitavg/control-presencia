package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

import static org.junit.jupiter.api.Assertions.*;

class TimeSlotTest {
    @Test
    void should_parse_a_time_slot() {
        assertEquals(new TimeSlot(LocalTime.of(8, 0), LocalTime.of(15, 0)), TimeSlot.between("08:00", "15:00"));
    }

    @Test
    void should_not_cross_midnight_in_a_day_slot() {
        assertFalse(TimeSlot.between("08:00", "15:00").crossesMidnight());
    }

    @Test
    void should_cross_midnight_in_a_night_slot() {
        assertTrue(TimeSlot.between("22:00", "08:00").crossesMidnight());
    }

    @Test
    void should_fail_with_a_wrong_time() {
        assertThrows(DateTimeParseException.class, () -> TimeSlot.between("25:00", "08:00"));
    }
}
