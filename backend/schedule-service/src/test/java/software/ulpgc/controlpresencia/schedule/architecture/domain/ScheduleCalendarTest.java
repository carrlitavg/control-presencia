package software.ulpgc.controlpresencia.schedule.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleCalendarTest {
    @Test
    void should_give_the_slots_when_every_rule_allows_the_day() {
        assertEquals(List.of(morning()), calendarWith(List.of(allowing(), allowing())).slotsOn(monday()));
    }

    @Test
    void should_give_no_slots_when_one_rule_forbids_the_day() {
        assertEquals(List.of(), calendarWith(List.of(allowing(), forbidding())).slotsOn(monday()));
    }

    @Test
    void should_give_the_slots_without_rules() {
        assertEquals(List.of(morning()), calendarWith(List.of()).slotsOn(monday()));
    }

    @Test
    void should_stop_working_a_day_when_a_forbidding_rule_is_added() {
        assertEquals(List.of(), calendarWith(List.of(allowing())).add(forbidding()).slotsOn(monday()));
    }

    @Test
    void should_keep_its_name_when_a_rule_is_added() {
        assertEquals("Oficina", calendarWith(List.of()).add(forbidding()).name());
    }

    private ScheduleCalendar calendarWith(List<WorkingDayRule> rules) {
        return new ScheduleCalendar("Oficina", office(), rules);
    }

    private WorkingDayRule allowing() {
        return date -> true;
    }

    private WorkingDayRule forbidding() {
        return date -> false;
    }

    private Schedule office() {
        return new ContinuousSchedule(morning());
    }

    private TimeSlot morning() {
        return TimeSlot.between("08:00", "15:00");
    }

    private LocalDate monday() {
        return LocalDate.of(2026, 11, 30);
    }
}
