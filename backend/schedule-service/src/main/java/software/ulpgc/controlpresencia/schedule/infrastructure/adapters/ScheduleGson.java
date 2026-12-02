package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.controlpresencia.schedule.architecture.domain.WorkingDayRule;
import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleGson {
    public static Gson create() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalTime.class, new LocalTimeConverter())
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Schedule.class, new InterfaceConverter<Schedule>())
                .registerTypeAdapter(WorkingDayRule.class, new InterfaceConverter<WorkingDayRule>())
                .create();
    }
}
