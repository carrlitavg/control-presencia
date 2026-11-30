package software.ulpgc.controlpresencia.schedule.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DayOffTest {
    @Test
    void should_have_no_slots() {
        assertEquals(List.of(), new DayOff().slotsOn(LocalDate.of(2026, 12, 1)));
    }
}
