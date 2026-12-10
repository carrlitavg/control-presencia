package software.ulpgc.controlpresencia.clocking.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ClockingTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));

    @Test
    void should_keep_its_data() {
        Clocking clocking = new Clocking("c1", "e1", ClockingType.In, MORNING);
        assertEquals("c1", clocking.id());
        assertEquals("e1", clocking.employeeId());
        assertEquals(ClockingType.In, clocking.type());
        assertEquals(MORNING, clocking.moment());
    }

    @Test
    void should_create_a_clocking_in() {
        assertEquals(new Clocking("c1", "e1", ClockingType.In, MORNING), Clocking.in("c1", "e1", MORNING));
    }

    @Test
    void should_create_a_clocking_out() {
        assertEquals(new Clocking("c1", "e1", ClockingType.Out, MORNING), Clocking.out("c1", "e1", MORNING));
    }
}
