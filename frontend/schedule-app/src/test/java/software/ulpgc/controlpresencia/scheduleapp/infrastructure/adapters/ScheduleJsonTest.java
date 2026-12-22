package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScheduleJsonTest {
    @Test
    public void should_write_a_split_schedule_with_its_working_days() {
        JsonObject json = ScheduleJson.of(new ScheduleDraft("Tienda", ScheduleType.Split, List.of(slot("08:00", "13:00"), slot("16:00", "19:00")), LocalDate.now(), Set.of(DayOfWeek.MONDAY), Set.of()));
        assertEquals("SplitSchedule", json.getAsJsonObject("schedule").get("type").getAsString());
        assertEquals("16:00", json.getAsJsonObject("schedule").getAsJsonObject("data").getAsJsonObject("second").get("start").getAsString());
        assertEquals("MONDAY", json.getAsJsonArray("rules").get(0).getAsJsonObject().getAsJsonObject("data").getAsJsonArray("days").get(0).getAsString());
    }

    @Test
    public void should_write_a_day_off_in_a_shift_rotation() {
        JsonObject json = ScheduleJson.of(new ScheduleDraft("Guardias", ScheduleType.Shift, List.of(slot("22:00", "06:00"), TimeSlot.DAY_OFF), LocalDate.of(2026, 12, 1), Set.of(), Set.of()));
        assertEquals("DayOff",
                json.getAsJsonObject("schedule").getAsJsonObject("data").getAsJsonArray("rotation").get(1).getAsJsonObject().get("type").getAsString());
    }

    private TimeSlot slot(String start, String end) {
        return new TimeSlot(LocalTime.parse(start), LocalTime.parse(end));
    }
}
