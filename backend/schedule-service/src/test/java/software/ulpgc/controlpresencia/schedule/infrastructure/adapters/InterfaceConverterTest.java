package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InterfaceConverterTest {
    @Test
    void should_write_the_type_of_the_schedule() {
        assertTrue(gson().toJson(office(), Schedule.class).contains("ContinuousSchedule"));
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

    private Schedule roundTrip(Schedule schedule) {
        return gson().fromJson(gson().toJson(schedule, Schedule.class), Schedule.class);
    }

    private Gson gson() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalTime.class, new LocalTimeConverter())
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Schedule.class, new InterfaceConverter<Schedule>())
                .create();
    }

    private Schedule office() {
        return new ContinuousSchedule(TimeSlot.between("08:00", "15:00"));
    }

    private Schedule restaurant() {
        return new SplitSchedule(TimeSlot.between("12:00", "16:00"), TimeSlot.between("20:00", "23:30"));
    }

    private Schedule hospital() {
        return new ShiftSchedule(LocalDate.of(2026, 12, 1), List.of(office(), new DayOff()));
    }
}
