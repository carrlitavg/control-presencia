package software.ulpgc.controlpresencia.compliance.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;
import software.ulpgc.controlpresencia.timechange.architecture.model.WorkPeriod;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClockingDayTest {
    private static final ZoneId CANARY = ZoneId.of("Atlantic/Canary");
    private static final LocalDate MONDAY = LocalDate.of(2027, 1, 11);

    @Test
    void should_keep_only_the_clockings_of_the_day() {
        List<Clocking> history = List.of(in(10, 8), out(10, 15), in(11, 8), out(11, 15), in(12, 8));
        assertEquals(List.of(in(11, 8), out(11, 15)), ClockingDay.of(MONDAY, history).clockings());
    }

    @Test
    void a_night_shift_should_keep_its_clock_out_of_the_next_day() {
        List<Clocking> history = List.of(in(11, 22), out(12, 6));
        assertEquals(List.of(in(11, 22), out(12, 6)), ClockingDay.of(MONDAY, history).clockings());
    }

    @Test
    void the_next_day_should_not_keep_the_clock_out_of_the_night_before() {
        List<Clocking> history = List.of(in(11, 22), out(12, 6));
        assertTrue(ClockingDay.of(MONDAY.plusDays(1), history).isEmpty());
    }

    @Test
    void a_split_day_should_have_two_work_periods() {
        List<Clocking> history = List.of(in(11, 10), out(11, 14), in(11, 17), out(11, 21));
        assertEquals(List.of(period(10, 14), period(17, 21)), ClockingDay.of(MONDAY, history).workPeriods());
    }

    @Test
    void an_in_without_out_should_be_pending_and_not_count_as_worked() {
        ClockingDay day = ClockingDay.of(MONDAY, List.of(in(11, 8)));
        assertTrue(day.isClockedIn());
        assertEquals(List.of(), day.workPeriods());
    }

    @Test
    void should_keep_only_the_clockings_of_a_planned_period() {
        ClockingDay day = ClockingDay.of(MONDAY, List.of(in(11, 10), out(11, 14), in(11, 17), out(11, 21)));
        assertEquals(List.of(in(11, 17), out(11, 21)), day.during(planned(16, 22)).clockings());
    }

    @Test
    void an_in_without_out_should_belong_to_the_planned_period() {
        ClockingDay day = ClockingDay.of(MONDAY, List.of(in(11, 17)));
        assertEquals(List.of(in(11, 17)), day.during(planned(16, 22)).clockings());
    }

    private static PlannedPeriod planned(int start, int end) {
        return new PlannedPeriod(MONDAY, LocalTime.of(start, 0), LocalTime.of(end, 0), CANARY);
    }

    private static Clocking in(int day, int hour) {
        return new Clocking(ClockingType.In, moment(day, hour));
    }

    private static Clocking out(int day, int hour) {
        return new Clocking(ClockingType.Out, moment(day, hour));
    }

    private static WorkPeriod period(int start, int end) {
        return WorkPeriod.between(moment(11, start), moment(11, end));
    }

    private static ZonedDateTime moment(int day, int hour) {
        return ZonedDateTime.of(2027, 1, day, hour, 0, 0, 0, CANARY);
    }
}
