package software.ulpgc.controlpresencia.compliance.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ClockingTest {
    private static final ZonedDateTime NIGHT = ZonedDateTime.of(2027, 1, 11, 22, 0, 0, 0, ZoneId.of("Atlantic/Canary"));

    @Test
    void an_in_should_start_on_its_own_date() {
        assertTrue(new Clocking(ClockingType.In, NIGHT).startsOn(LocalDate.of(2027, 1, 11)));
    }

    @Test
    void an_in_should_not_start_on_another_date() {
        assertFalse(new Clocking(ClockingType.In, NIGHT).startsOn(LocalDate.of(2027, 1, 12)));
    }

    @Test
    void an_out_should_never_start_a_day() {
        assertFalse(new Clocking(ClockingType.Out, NIGHT).startsOn(LocalDate.of(2027, 1, 11)));
    }
}
