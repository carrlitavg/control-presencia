package software.ulpgc.controlpresencia.clocking.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClockingHistoryTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);

    @Test
    void should_keep_only_the_clockings_of_the_employee_in_order() {
        List<Clocking> all = List.of(
                Clocking.out("c2", "e1", AFTERNOON),
                Clocking.in("c3", "e2", MORNING),
                Clocking.in("c1", "e1", MORNING));
        assertEquals(List.of(Clocking.in("c1", "e1", MORNING), Clocking.out("c2", "e1", AFTERNOON)),
                ClockingHistory.of("e1", all).clockings());
    }

    @Test
    void should_not_be_clocked_in_without_clockings() {
        assertFalse(ClockingHistory.of("e1", List.of()).isClockedIn());
    }

    @Test
    void should_be_clocked_in_if_the_last_clocking_is_in() {
        assertTrue(ClockingHistory.of("e1", List.of(Clocking.in("c1", "e1", MORNING))).isClockedIn());
    }

    @Test
    void should_not_be_clocked_in_if_the_last_clocking_is_out() {
        List<Clocking> all = List.of(Clocking.out("c2", "e1", AFTERNOON), Clocking.in("c1", "e1", MORNING));
        assertFalse(ClockingHistory.of("e1", all).isClockedIn());
    }

    @Test
    void should_order_well_the_night_the_clocks_go_back() {
        ZoneId madrid = ZoneId.of("Europe/Madrid");
        ZonedDateTime firstTwoThirty = ZonedDateTime.ofLocal(LocalDateTime.of(2027, 10, 31, 2, 30), madrid, ZoneOffset.ofHours(2));
        ZonedDateTime secondTwoThirty = firstTwoThirty.withLaterOffsetAtOverlap();
        List<Clocking> all = List.of(Clocking.out("c2", "e1", secondTwoThirty), Clocking.in("c1", "e1", firstTwoThirty));
        assertFalse(ClockingHistory.of("e1", all).isClockedIn());
    }
}
