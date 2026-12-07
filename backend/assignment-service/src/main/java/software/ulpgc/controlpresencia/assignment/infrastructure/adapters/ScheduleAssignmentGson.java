package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.LocalDate;

public class ScheduleAssignmentGson {
    public static Gson create() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .create();
    }
}
