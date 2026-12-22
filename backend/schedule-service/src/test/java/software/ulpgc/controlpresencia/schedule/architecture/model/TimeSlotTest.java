package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class TimeSlotTest {
    @Test
    void should_be_complete_with_start_and_end() {
        assertTrue(new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00")).isComplete());
    }

    @Test
    void should_not_be_complete_when_something_is_missing() {
        assertFalse(new TimeSlot(null, LocalTime.parse("15:00")).isComplete());
        assertFalse(new TimeSlot(LocalTime.parse("08:00"), null).isComplete());
    }
}
