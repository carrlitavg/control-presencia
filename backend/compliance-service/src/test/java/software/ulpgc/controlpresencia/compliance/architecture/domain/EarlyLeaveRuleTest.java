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

class EarlyLeaveRuleTest {
    private static final ZoneId CANARY = ZoneId.of("Atlantic/Canary");
    private static final LocalDate MONDAY = LocalDate.of(2027, 1, 11);
    private static final List<PlannedPeriod> OFFICE = List.of(new PlannedPeriod(MONDAY, LocalTime.of(8, 0), LocalTime.of(15, 0), CANARY));
    private static final List<PlannedPeriod> RESTAURANT = List.of(
            new PlannedPeriod(MONDAY, LocalTime.of(10, 0), LocalTime.of(14, 0), CANARY),
            new PlannedPeriod(MONDAY, LocalTime.of(19, 0), LocalTime.of(23, 0), CANARY));
    private static final ZonedDateTime NEXT_DAY = ZonedDateTime.of(MONDAY.plusDays(1), LocalTime.NOON, CANARY);
    private final EarlyLeaveRule rule = new EarlyLeaveRule();

    @Test
    void clocking_out_before_the_end_should_be_an_early_leave() {
        assertTrue(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0)), new Clocking(ClockingType.Out, at(14, 30))), NEXT_DAY));
    }

    @Test
    void clocking_out_at_the_end_should_not_be_an_early_leave() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0)), new Clocking(ClockingType.Out, at(15, 0))), NEXT_DAY));
    }

    @Test
    void an_in_without_out_should_not_be_an_early_leave() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0))), NEXT_DAY));
    }

    @Test
    void a_break_in_the_middle_of_the_day_should_not_be_an_early_leave() {
        assertFalse(rule.detects(OFFICE, day(new Clocking(ClockingType.In, at(8, 0)), new Clocking(ClockingType.Out, at(11, 0))), at(11, 15)));
    }

    @Test
    void leaving_the_first_slot_before_its_end_should_be_an_early_leave() {
        assertTrue(rule.detects(RESTAURANT, day(new Clocking(ClockingType.In, at(10, 0)), new Clocking(ClockingType.Out, at(12, 0)), new Clocking(ClockingType.In, at(19, 0)), new Clocking(ClockingType.Out, at(23, 0))), NEXT_DAY));
    }

    @Test
    void leaving_both_slots_at_their_end_should_not_be_an_early_leave() {
        assertFalse(rule.detects(RESTAURANT, day(new Clocking(ClockingType.In, at(10, 0)), new Clocking(ClockingType.Out, at(14, 0)), new Clocking(ClockingType.In, at(19, 0)), new Clocking(ClockingType.Out, at(23, 0))), NEXT_DAY));
    }

    private static ClockingDay day(Clocking... clockings) {
        return new ClockingDay(List.of(clockings));
    }

    private static ZonedDateTime at(int hour, int minute) {
        return ZonedDateTime.of(MONDAY, LocalTime.of(hour, minute), CANARY);
    }
}
