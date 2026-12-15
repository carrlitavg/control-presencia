package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.Duration;
import java.time.LocalDate;

public class ComplianceGson {
    public static Gson create() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Duration.class, new DurationConverter())
                .create();
    }
}
