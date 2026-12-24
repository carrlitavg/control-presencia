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

class PendingClockOutRuleTest {
    private static final ZoneId CANARY = ZoneId.of("Atlantic/Canary");
    private static final LocalDate MONDAY = LocalDate.of(2027, 1, 11);
    private static final List<PlannedPeriod> OFFICE = List.of(new PlannedPeriod(MONDAY, LocalTime.of(8, 0), LocalTime.of(15, 0), CANARY));
    private static final List<PlannedPeriod> RESTAURANT = List.of(
            new PlannedPeriod(MONDAY, LocalTime.of(10, 0), LocalTime.of(14, 0), CANARY),
            new PlannedPeriod(MONDAY, LocalTime.of(19, 0), LocalTime.of(23, 0), CANARY));
    private static final ZonedDateTime NEXT_DAY = ZonedDateTime.of(MONDAY.plusDays(1), LocalTime.NOON, CANARY);
    private final PendingClockOutRule rule = new PendingClockOutRule();

    @Test
    void an_in_without_out_should_be_a_pending_clock_out() {
        assertTrue(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0))), NEXT_DAY));
    }

    @Test
    void an_in_with_its_out_should_not_be_a_pending_clock_out() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0)), new Clocking(ClockingType.Out, at(15, 0))), NEXT_DAY));
    }

    @Test
    void someone_who_is_still_working_should_not_have_a_pending_clock_out() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0))), at(12, 0)));
    }

    @Test
    void an_in_on_a_day_off_should_be_a_pending_clock_out() {
        assertTrue(rule.detects(List.of(), day(new Clocking(ClockingType.In, at(8, 0))), at(12, 0)));
    }

    @Test
    void someone_working_the_second_slot_should_not_have_a_pending_clock_out() {
        assertFalse(rule.detects(RESTAURANT, day(new Clocking(ClockingType.In, at(19, 0))), at(20, 0)));
    }

    private static ClockingDay day(Clocking... clockings) {
        return new ClockingDay(List.of(clockings));
    }

    private static ZonedDateTime at(int hour, int minute) {
        return ZonedDateTime.of(MONDAY, LocalTime.of(hour, minute), CANARY);
    }
}
