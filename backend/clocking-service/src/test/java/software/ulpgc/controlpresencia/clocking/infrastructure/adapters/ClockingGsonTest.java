package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ClockingGsonTest {
    @Test
    void should_read_back_the_clocking_it_wrote() {
        Gson gson = ClockingGson.create();
        Clocking clocking = Clocking.in("c1", "e1", ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary")), "app");
        assertEquals(clocking, gson.fromJson(gson.toJson(clocking), Clocking.class));
    }
}
