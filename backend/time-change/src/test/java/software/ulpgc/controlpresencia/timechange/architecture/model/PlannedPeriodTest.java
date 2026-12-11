package software.ulpgc.controlpresencia.timechange.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

import static java.time.Duration.ofHours;
import static org.junit.jupiter.api.Assertions.*;

class PlannedPeriodTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");

    @Test
    void an_office_day_should_end_the_same_day() {
        WorkPeriod period = planned(LocalDate.of(2026, 12, 14), "08:00", "15:00").toWorkPeriod();
        assertEquals(LocalDate.of(2026, 12, 14), period.end().toLocalDate());
        assertEquals(ofHours(7), period.duration());
    }

    @Test
    void a_night_shift_should_end_the_next_day() {
        WorkPeriod period = planned(LocalDate.of(2026, 12, 14), "22:00", "06:00").toWorkPeriod();
        assertEquals(LocalDate.of(2026, 12, 15), period.end().toLocalDate());
        assertEquals(ofHours(8), period.duration());
    }

    @Test
    void the_night_the_clocks_go_back_should_plan_9_hours() {
        assertEquals(ofHours(9), planned(LocalDate.of(2026, 10, 24), "22:00", "06:00").toWorkPeriod().duration());
    }

    @Test
    void the_night_the_clocks_go_forward_should_plan_7_hours() {
        assertEquals(ofHours(7), planned(LocalDate.of(2026, 3, 28), "22:00", "06:00").toWorkPeriod().duration());
    }

    @Test
    void a_start_that_does_not_exist_should_move_forward() {
        WorkPeriod period = planned(LocalDate.of(2026, 3, 29), "02:30", "10:00").toWorkPeriod();
        assertEquals(LocalTime.of(3, 30), period.start().toLocalTime());
    }

    @Test
    void the_clock_duration_should_not_see_the_time_change() {
        assertEquals(ofHours(8), planned(LocalDate.of(2026, 10, 24), "22:00", "06:00").clockDuration());
        assertEquals(ofHours(8), planned(LocalDate.of(2026, 3, 28), "22:00", "06:00").clockDuration());
    }

    private static PlannedPeriod planned(LocalDate date, String start, String end) {
        return new PlannedPeriod(date, LocalTime.parse(start), LocalTime.parse(end), MADRID);
    }
}
