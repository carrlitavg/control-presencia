package software.ulpgc.controlpresencia.compliance.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AbsentRuleTest {
    private static final ZoneId CANARY = ZoneId.of("Atlantic/Canary");
    private static final LocalDate MONDAY = LocalDate.of(2027, 1, 11);
    private static final List<PlannedPeriod> OFFICE = List.of(new PlannedPeriod(MONDAY, LocalTime.of(8, 0), LocalTime.of(15, 0), CANARY));
    private static final ZonedDateTime NEXT_DAY = ZonedDateTime.of(MONDAY.plusDays(1), LocalTime.NOON, CANARY);
    private final AbsentRule rule = new AbsentRule();

    @Test
    void no_clockings_on_a_working_day_should_be_absent() {
        assertTrue(rule.detects(OFFICE, day(), NEXT_DAY));
    }

    @Test
    void no_clockings_on_a_day_off_should_not_be_absent() {
        assertFalse(rule.detects(List.of(), day(), NEXT_DAY));
    }

    @Test
    void clocking_in_should_not_be_absent() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0))), NEXT_DAY));
    }

    @Test
    void a_shift_that_has_not_started_should_not_be_absent() {
        assertFalse(rule.detects(OFFICE, day(), at(7, 59)));
    }

    private static ClockingDay day(Clocking... clockings) {
        return new ClockingDay(List.of(clockings));
    }

    private static ZonedDateTime at(int hour, int minute) {
        return ZonedDateTime.of(MONDAY, LocalTime.of(hour, minute), CANARY);
    }
}
