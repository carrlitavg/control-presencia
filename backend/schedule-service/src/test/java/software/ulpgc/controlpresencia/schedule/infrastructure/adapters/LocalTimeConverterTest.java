package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class LocalTimeConverterTest {
    @Test
    void should_write_a_time_as_text() {
        assertEquals("\"08:00\"", gson().toJson(LocalTime.of(8, 0)));
    }

    @Test
    void should_read_a_time_from_text() {
        assertEquals(LocalTime.of(8, 0), gson().fromJson("\"08:00\"", LocalTime.class));
    }

    private Gson gson() {
        return new GsonBuilder().registerTypeAdapter(LocalTime.class, new LocalTimeConverter()).create();
    }
}
