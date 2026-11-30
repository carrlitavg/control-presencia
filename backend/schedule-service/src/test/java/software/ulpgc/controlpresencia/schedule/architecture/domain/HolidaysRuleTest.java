package software.ulpgc.controlpresencia.schedule.architecture.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class HolidaysRuleTest {
    @Test
    void should_allow_a_normal_day() {
        assertTrue(christmas().allows(LocalDate.of(2026, 12, 24)));
    }

    @Test
    void should_not_allow_a_holiday() {
        assertFalse(christmas().allows(LocalDate.of(2026, 12, 25)));
    }

    private WorkingDayRule christmas() {
        return new HolidaysRule(Set.of(LocalDate.of(2026, 12, 25)));
    }
}
