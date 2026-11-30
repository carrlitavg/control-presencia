package software.ulpgc.controlpresencia.schedule.architecture.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static java.time.DayOfWeek.*;
import static org.junit.jupiter.api.Assertions.*;

class DaysOfWeekRuleTest {
    @Test
    void should_allow_a_day_of_the_week() {
        assertTrue(mondayToFriday().allows(LocalDate.of(2026, 11, 30)));
    }

    @Test
    void should_not_allow_a_day_out_of_the_week() {
        assertFalse(mondayToFriday().allows(LocalDate.of(2026, 12, 6)));
    }

    private WorkingDayRule mondayToFriday() {
        return new DaysOfWeekRule(Set.of(MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY));
    }
}
