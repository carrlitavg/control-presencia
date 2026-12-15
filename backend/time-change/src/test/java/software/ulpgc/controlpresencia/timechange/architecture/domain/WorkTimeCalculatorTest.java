package software.ulpgc.controlpresencia.timechange.architecture.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;
import software.ulpgc.controlpresencia.timechange.architecture.model.WorkPeriod;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static java.time.Duration.ZERO;
import static java.time.Duration.ofHours;
import static org.junit.jupiter.api.Assertions.*;

class WorkTimeCalculatorTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private final WorkTimeCalculator calculator = new WorkTimeCalculator();

    @Test
    void working_the_whole_shift_the_night_the_clocks_go_back_should_give_a_zero_balance() {
        List<PlannedPeriod> planned = List.of(planned(2026, 10, 24, "22:00", "06:00"));
        List<WorkPeriod> worked = List.of(worked(2026, 10, 24, 22, 2026, 10, 25, 6));
        assertEquals(ZERO, calculator.balance(planned, worked));
    }

    @Test
    void working_the_whole_shift_the_night_the_clocks_go_forward_should_give_a_zero_balance() {
        List<PlannedPeriod> planned = List.of(planned(2026, 3, 28, "22:00", "06:00"));
        List<WorkPeriod> worked = List.of(worked(2026, 3, 28, 22, 2026, 3, 29, 6));
        assertEquals(ZERO, calculator.balance(planned, worked));
    }

    @Test
    void leaving_one_hour_late_should_give_one_hour_more() {
        List<PlannedPeriod> planned = List.of(planned(2026, 12, 14, "08:00", "15:00"));
        List<WorkPeriod> worked = List.of(worked(2026, 12, 14, 8, 2026, 12, 14, 16));
        assertEquals(ofHours(1), calculator.balance(planned, worked));
    }

    @Test
    void leaving_one_hour_early_should_give_one_hour_less() {
        List<PlannedPeriod> planned = List.of(planned(2026, 12, 14, "08:00", "15:00"));
        List<WorkPeriod> worked = List.of(worked(2026, 12, 14, 8, 2026, 12, 14, 14));
        assertEquals(ofHours(-1), calculator.balance(planned, worked));
    }

    @Test
    void a_split_shift_should_add_both_slots() {
        List<PlannedPeriod> planned = List.of(planned(2026, 12, 14, "10:00", "14:00"), planned(2026, 12, 14, "18:00", "22:00"));
        List<WorkPeriod> worked = List.of(worked(2026, 12, 14, 10, 2026, 12, 14, 14), worked(2026, 12, 14, 18, 2026, 12, 14, 22));
        assertEquals(ZERO, calculator.balance(planned, worked));
    }

    @Test
    void the_night_the_clocks_go_back_should_have_one_hour_of_time_change() {
        assertEquals(ofHours(1), calculator.timeChange(List.of(planned(2026, 10, 24, "22:00", "06:00"))));
    }

    @Test
    void the_night_the_clocks_go_forward_should_have_one_hour_less_of_time_change() {
        assertEquals(ofHours(-1), calculator.timeChange(List.of(planned(2026, 3, 28, "22:00", "06:00"))));
    }

    @Test
    void a_normal_night_should_have_no_time_change() {
        assertEquals(ZERO, calculator.timeChange(List.of(planned(2026, 12, 14, "22:00", "06:00"))));
    }

    @Test
    void the_total_of_a_split_day_should_add_both_periods() {
        List<WorkPeriod> worked = List.of(worked(2026, 12, 14, 10, 2026, 12, 14, 14), worked(2026, 12, 14, 17, 2026, 12, 14, 21));
        assertEquals(ofHours(8), calculator.total(worked));
    }

    private static PlannedPeriod planned(int year, int month, int day, String start, String end) {
        return new PlannedPeriod(LocalDate.of(year, month, day), LocalTime.parse(start), LocalTime.parse(end), MADRID);
    }

    private static WorkPeriod worked(int y1, int m1, int d1, int h1, int y2, int m2, int d2, int h2) {
        return WorkPeriod.between(ZonedDateTime.of(y1, m1, d1, h1, 0, 0, 0, MADRID), ZonedDateTime.of(y2, m2, d2, h2, 0, 0, 0, MADRID));
    }
}
