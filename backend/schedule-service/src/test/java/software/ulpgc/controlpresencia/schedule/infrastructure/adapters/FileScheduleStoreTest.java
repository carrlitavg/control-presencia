package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.*;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static java.time.DayOfWeek.*;
import static org.junit.jupiter.api.Assertions.*;

class FileScheduleStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_slots_it_saved() {
        store().save("office", office());
        assertEquals(List.of(morning()), store().load("office").slotsOn(LocalDate.of(2026, 11, 30)));
    }

    @Test
    void should_load_the_same_rules_it_saved() {
        store().save("office", office());
        assertEquals(List.of(), store().load("office").slotsOn(LocalDate.of(2026, 12, 6)));
        assertEquals(List.of(), store().load("office").slotsOn(LocalDate.of(2026, 12, 25)));
    }

    @Test
    void should_fail_when_the_schedule_does_not_exist() {
        assertThrows(ScheduleNotFoundException.class, () -> store().load("unknown"));
    }

    private FileScheduleStore store() {
        return new FileScheduleStore(folder);
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar(new ContinuousSchedule(morning()), List.of(
                new DaysOfWeekRule(Set.of(MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY)),
                new HolidaysRule(Set.of(LocalDate.of(2026, 12, 25)))));
    }

    private TimeSlot morning() {
        return TimeSlot.between("08:00", "15:00");
    }
}
