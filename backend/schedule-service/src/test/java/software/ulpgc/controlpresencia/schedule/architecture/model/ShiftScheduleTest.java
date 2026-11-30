package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShiftScheduleTest {
    @Test
    void should_give_the_slot_of_each_day() {
        assertEquals(List.of(morning()), hospital().slotsOn(LocalDate.of(2026, 12, 1)));
        assertEquals(List.of(night()), hospital().slotsOn(LocalDate.of(2026, 12, 2)));
    }

    @Test
    void should_give_no_slots_on_a_day_off() {
        assertEquals(List.of(), hospital().slotsOn(LocalDate.of(2026, 12, 3)));
    }

    @Test
    void should_start_again_after_the_rotation() {
        assertEquals(List.of(morning()), hospital().slotsOn(LocalDate.of(2026, 12, 4)));
    }

    @Test
    void should_work_before_the_start() {
        assertEquals(List.of(), hospital().slotsOn(LocalDate.of(2026, 11, 30)));
    }

    private Schedule hospital() {
        return new ShiftSchedule(LocalDate.of(2026, 12, 1),
                List.of(new ContinuousSchedule(morning()), new ContinuousSchedule(night()), new DayOff()));
    }

    private TimeSlot morning() {
        return TimeSlot.between("07:00", "15:00");
    }

    private TimeSlot night() {
        return TimeSlot.between("22:00", "08:00");
    }
}
