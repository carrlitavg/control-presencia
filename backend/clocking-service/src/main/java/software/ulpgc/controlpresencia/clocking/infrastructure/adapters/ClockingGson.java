package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.ZonedDateTime;

public class ClockingGson {
    public static Gson create() {
        return new GsonBuilder()
                .registerTypeAdapter(ZonedDateTime.class, new ZonedDateTimeConverter())
                .create();
    }
}
