package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.domain.DaysOfWeekRule;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.model.SplitSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static java.time.DayOfWeek.*;
import static org.junit.jupiter.api.Assertions.*;

class ScheduleGsonTest {
    @Test
    void should_read_back_the_calendar_it_wrote() {
        Gson gson = ScheduleGson.create();
        ScheduleCalendar calendar = gson.fromJson(gson.toJson(restaurant()), ScheduleCalendar.class);
        assertEquals(List.of(lunch(), dinner()), calendar.slotsOn(LocalDate.of(2026, 12, 2)));
        assertEquals(List.of(), calendar.slotsOn(LocalDate.of(2026, 12, 1)));
        assertEquals("Restaurante", calendar.name());
    }

    private ScheduleCalendar restaurant() {
        return new ScheduleCalendar("Restaurante", new SplitSchedule(lunch(), dinner()),
                List.of(new DaysOfWeekRule(Set.of(WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY))));
    }

    private TimeSlot lunch() {
        return new TimeSlot(LocalTime.parse("12:00"), LocalTime.parse("16:00"));
    }

    private TimeSlot dinner() {
        return new TimeSlot(LocalTime.parse("20:00"), LocalTime.parse("23:30"));
    }
}
