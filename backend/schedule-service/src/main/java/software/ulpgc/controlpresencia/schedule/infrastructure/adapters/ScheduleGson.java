package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.controlpresencia.schedule.architecture.domain.DaysOfWeekRule;
import software.ulpgc.controlpresencia.schedule.architecture.domain.HolidaysRule;
import software.ulpgc.controlpresencia.schedule.architecture.domain.WorkingDayRule;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.DayOff;
import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.ShiftSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.SplitSchedule;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ScheduleGson {
    public static Gson create() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalTime.class, new LocalTimeConverter())
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Schedule.class, new InterfaceConverter<>(schedules()))
                .registerTypeAdapter(WorkingDayRule.class, new InterfaceConverter<>(rules()))
                .create();
    }

    private static List<Class<? extends Schedule>> schedules() {
        return List.of(ContinuousSchedule.class, SplitSchedule.class, ShiftSchedule.class, DayOff.class);
    }

    private static List<Class<? extends WorkingDayRule>> rules() {
        return List.of(DaysOfWeekRule.class, HolidaysRule.class);
    }
}
