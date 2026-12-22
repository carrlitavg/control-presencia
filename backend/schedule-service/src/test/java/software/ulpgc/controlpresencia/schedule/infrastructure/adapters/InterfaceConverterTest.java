package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InterfaceConverterTest {
    @Test
    void should_write_the_type_of_the_schedule() {
        assertTrue(gson().toJson(office(), Schedule.class).startsWith("{\"type\":\"ContinuousSchedule\""));
    }

    @Test
    void should_read_a_continuous_schedule() {
        assertEquals(office(), roundTrip(office()));
    }

    @Test
    void should_read_a_split_schedule() {
        assertEquals(restaurant(), roundTrip(restaurant()));
    }

    @Test
    void should_read_a_shift_schedule_with_a_day_off() {
        assertEquals(hospital(), roundTrip(hospital()));
    }

    @Test
    void should_reject_an_unknown_type() {
        assertThrows(JsonParseException.class, () -> gson().fromJson("{\"type\":\"java.lang.String\",\"data\":\"hola\"}", Schedule.class));
    }

    @Test
    void should_reject_a_schedule_without_type() {
        assertThrows(JsonParseException.class, () -> gson().fromJson("{\"data\":{}}", Schedule.class));
    }

    private Schedule roundTrip(Schedule schedule) {
        return gson().fromJson(gson().toJson(schedule, Schedule.class), Schedule.class);
    }

    private Gson gson() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalTime.class, new LocalTimeConverter())
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Schedule.class, new InterfaceConverter<Schedule>(List.of(ContinuousSchedule.class, SplitSchedule.class, ShiftSchedule.class, DayOff.class)))
                .create();
    }

    private Schedule office() {
        return new ContinuousSchedule(new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00")));
    }

    private Schedule restaurant() {
        return new SplitSchedule(new TimeSlot(LocalTime.parse("12:00"), LocalTime.parse("16:00")), new TimeSlot(LocalTime.parse("20:00"), LocalTime.parse("23:30")));
    }

    private Schedule hospital() {
        return new ShiftSchedule(LocalDate.of(2026, 12, 1), List.of(office(), new DayOff()));
    }
}
