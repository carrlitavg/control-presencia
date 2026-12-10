package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ZonedDateTimeConverterTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));

    @Test
    void should_write_a_moment_as_text() {
        assertEquals("\"2027-01-11T08:00Z[Atlantic/Canary]\"", gson().toJson(MORNING));
    }

    @Test
    void should_read_a_moment_from_text() {
        assertEquals(MORNING, gson().fromJson("\"2027-01-11T08:00Z[Atlantic/Canary]\"", ZonedDateTime.class));
    }

    @Test
    void should_keep_the_second_two_thirty_the_night_the_clocks_go_back() {
        ZonedDateTime first = ZonedDateTime.ofLocal(LocalDateTime.of(2027, 10, 31, 2, 30), ZoneId.of("Europe/Madrid"), ZoneOffset.ofHours(2));
        ZonedDateTime second = first.withLaterOffsetAtOverlap();
        assertEquals(second, gson().fromJson(gson().toJson(second), ZonedDateTime.class));
    }

    private Gson gson() {
        return new GsonBuilder().registerTypeAdapter(ZonedDateTime.class, new ZonedDateTimeConverter()).create();
    }
}
