package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LocalDateConverterTest {
    @Test
    void should_write_a_date_as_text() {
        assertEquals("\"2026-12-25\"", gson().toJson(LocalDate.of(2026, 12, 25)));
    }

    @Test
    void should_read_a_date_from_text() {
        assertEquals(LocalDate.of(2026, 12, 25), gson().fromJson("\"2026-12-25\"", LocalDate.class));
    }

    private Gson gson() {
        return new GsonBuilder().registerTypeAdapter(LocalDate.class, new LocalDateConverter()).create();
    }
}
