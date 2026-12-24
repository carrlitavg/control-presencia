package software.ulpgc.controlpresencia.compliance.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LateRuleTest {
    private static final ZoneId CANARY = ZoneId.of("Atlantic/Canary");
    private static final LocalDate MONDAY = LocalDate.of(2027, 1, 11);
    private static final List<PlannedPeriod> OFFICE = List.of(new PlannedPeriod(MONDAY, LocalTime.of(8, 0), LocalTime.of(15, 0), CANARY));
    private static final List<PlannedPeriod> RESTAURANT = List.of(
            new PlannedPeriod(MONDAY, LocalTime.of(10, 0), LocalTime.of(14, 0), CANARY),
            new PlannedPeriod(MONDAY, LocalTime.of(19, 0), LocalTime.of(23, 0), CANARY));
    private static final ZonedDateTime NEXT_DAY = ZonedDateTime.of(MONDAY.plusDays(1), LocalTime.NOON, CANARY);
    private final LateRule rule = new LateRule(Duration.ofMinutes(3));

    @Test
    void clocking_in_within_the_tolerance_should_not_be_late() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 3)), new Clocking(ClockingType.Out, at(15, 0))), NEXT_DAY));
    }

    @Test
    void clocking_in_after_the_tolerance_should_be_late() {
        assertTrue(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 4)), new Clocking(ClockingType.Out, at(15, 0))), NEXT_DAY));
    }

    @Test
    void working_on_a_day_off_should_not_be_late() {
        assertFalse(rule.detects(List.of(), day(new Clocking(ClockingType.In, at(9, 0))), NEXT_DAY));
    }

    @Test
    void clocking_in_late_to_the_second_slot_should_be_late() {
        assertTrue(rule.detects(RESTAURANT, day(new Clocking(ClockingType.In, at(10, 0)), new Clocking(ClockingType.Out, at(14, 0)), new Clocking(ClockingType.In, at(19, 40)), new Clocking(ClockingType.Out, at(23, 0))), NEXT_DAY));
    }

    @Test
    void clocking_in_on_time_to_both_slots_should_not_be_late() {
        assertFalse(rule.detects(RESTAURANT, day(new Clocking(ClockingType.In, at(10, 0)), new Clocking(ClockingType.Out, at(14, 0)), new Clocking(ClockingType.In, at(19, 0)), new Clocking(ClockingType.Out, at(23, 0))), NEXT_DAY));
    }

    private static ClockingDay day(Clocking... clockings) {
        return new ClockingDay(List.of(clockings));
    }

    private static ZonedDateTime at(int hour, int minute) {
        return ZonedDateTime.of(MONDAY, LocalTime.of(hour, minute), CANARY);
    }
}
