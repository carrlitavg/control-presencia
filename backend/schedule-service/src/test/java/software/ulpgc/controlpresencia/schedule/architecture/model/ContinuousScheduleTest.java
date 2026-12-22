package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContinuousScheduleTest {
    @Test
    void should_have_one_slot() {
        assertEquals(List.of(morning()), office().slotsOn(LocalDate.of(2026, 12, 1)));
    }

    @Test
    void should_have_the_same_slot_every_day() {
        assertEquals(office().slotsOn(LocalDate.of(2026, 12, 1)), office().slotsOn(LocalDate.of(2026, 12, 2)));
    }

    private Schedule office() {
        return new ContinuousSchedule(morning());
    }

    private TimeSlot morning() {
        return new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00"));
    }
}
