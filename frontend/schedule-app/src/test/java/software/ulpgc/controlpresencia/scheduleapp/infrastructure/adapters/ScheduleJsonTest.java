package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScheduleJsonTest {
    @Test
    public void should_write_a_split_schedule_with_its_working_days() {
        JsonObject json = ScheduleJson.of(new ScheduleDraft("Tienda", ScheduleType.Split, List.of("08:00-13:00", "16:00-19:00"), LocalDate.now(), Set.of(DayOfWeek.MONDAY), Set.of()));
        assertEquals("software.ulpgc.controlpresencia.schedule.architecture.model.SplitSchedule", json.getAsJsonObject("schedule").get("type").getAsString());
        assertEquals("16:00", json.getAsJsonObject("schedule").getAsJsonObject("data").getAsJsonObject("second").get("start").getAsString());
        assertEquals("MONDAY", json.getAsJsonArray("rules").get(0).getAsJsonObject().getAsJsonObject("data").getAsJsonArray("days").get(0).getAsString());
    }

    @Test
    public void should_write_a_day_off_in_a_shift_rotation() {
        JsonObject json = ScheduleJson.of(new ScheduleDraft("Guardias", ScheduleType.Shift, List.of("22:00-06:00", "libre"), LocalDate.of(2026, 12, 1), Set.of(), Set.of()));
        assertEquals("software.ulpgc.controlpresencia.schedule.architecture.model.DayOff",
                json.getAsJsonObject("schedule").getAsJsonObject("data").getAsJsonArray("rotation").get(1).getAsJsonObject().get("type").getAsString());
    }

    @Test
    public void should_reject_a_slot_without_dash() {
        assertThrows(InvalidScheduleException.class, () -> ScheduleJson.of(new ScheduleDraft("Oficina", ScheduleType.Continuous, List.of("08:00"), LocalDate.now(), Set.of(), Set.of())));
    }
}
