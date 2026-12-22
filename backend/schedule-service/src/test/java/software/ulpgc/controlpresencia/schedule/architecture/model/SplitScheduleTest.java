package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SplitScheduleTest {
    @Test
    void should_have_two_slots_in_order() {
        assertEquals(List.of(lunch(), dinner()), restaurant().slotsOn(LocalDate.of(2026, 12, 1)));
    }

    @Test
    void should_have_the_same_slots_every_day() {
        assertEquals(restaurant().slotsOn(LocalDate.of(2026, 12, 1)), restaurant().slotsOn(LocalDate.of(2026, 12, 2)));
    }

    private Schedule restaurant() {
        return new SplitSchedule(lunch(), dinner());
    }

    private TimeSlot lunch() {
        return new TimeSlot(LocalTime.parse("12:00"), LocalTime.parse("16:00"));
    }

    private TimeSlot dinner() {
        return new TimeSlot(LocalTime.parse("20:00"), LocalTime.parse("23:30"));
    }
}
