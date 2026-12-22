package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScheduleDraftTest {
    @Test
    public void should_accept_a_split_schedule_with_two_slots() {
        assertDoesNotThrow(() -> draft(ScheduleType.Split, List.of(slot("08:00", "13:00"), slot("16:00", "19:00"))));
    }

    @Test
    public void should_reject_a_continuous_schedule_with_two_slots() {
        assertThrows(InvalidScheduleException.class, () -> draft(ScheduleType.Continuous, List.of(slot("08:00", "13:00"), slot("16:00", "19:00"))));
    }

    @Test
    public void should_reject_a_shift_schedule_without_rotation() {
        assertThrows(InvalidScheduleException.class, () -> draft(ScheduleType.Shift, List.of()));
    }

    @Test
    public void should_reject_a_schedule_without_name() {
        assertThrows(InvalidScheduleException.class, () -> new ScheduleDraft(" ", ScheduleType.Continuous, List.of(slot("08:00", "15:00")), LocalDate.now(), Set.of(), Set.of()));
    }

    private ScheduleDraft draft(ScheduleType type, List<TimeSlot> slots) {
        return new ScheduleDraft("Oficina", type, slots, LocalDate.now(), Set.of(), Set.of());
    }

    private TimeSlot slot(String start, String end) {
        return new TimeSlot(LocalTime.parse(start), LocalTime.parse(end));
    }
}
