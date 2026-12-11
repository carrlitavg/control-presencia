package software.ulpgc.controlpresencia.timechange.architecture.model;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.timechange.architecture.domain.InvalidWorkPeriodException;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static java.time.Duration.ZERO;
import static java.time.Duration.ofHours;
import static org.junit.jupiter.api.Assertions.*;

class WorkPeriodTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");

    @Test
    void should_keep_its_data() {
        ZonedDateTime start = at(2026, 12, 14, 8);
        ZonedDateTime end = at(2026, 12, 14, 15);
        assertEquals(new WorkPeriod(start, end), WorkPeriod.between(start, end));
    }

    @Test
    void a_normal_night_shift_should_last_8_hours() {
        assertEquals(ofHours(8), WorkPeriod.between(at(2026, 12, 14, 22), at(2026, 12, 15, 6)).duration());
    }

    @Test
    void the_night_the_clocks_go_back_should_last_9_hours() {
        assertEquals(ofHours(9), WorkPeriod.between(at(2026, 10, 24, 22), at(2026, 10, 25, 6)).duration());
    }

    @Test
    void the_night_the_clocks_go_forward_should_last_7_hours() {
        assertEquals(ofHours(7), WorkPeriod.between(at(2026, 3, 28, 22), at(2026, 3, 29, 6)).duration());
    }

    @Test
    void a_period_that_ends_before_it_starts_should_throw_invalid_work_period_exception() {
        assertThrows(InvalidWorkPeriodException.class, () -> WorkPeriod.between(at(2026, 12, 14, 15), at(2026, 12, 14, 8)));
    }

    @Test
    void a_period_of_zero_minutes_should_be_allowed() {
        assertEquals(ZERO, WorkPeriod.between(at(2026, 12, 14, 8), at(2026, 12, 14, 8)).duration());
    }

    private static ZonedDateTime at(int year, int month, int day, int hour) {
        return ZonedDateTime.of(year, month, day, hour, 0, 0, 0, MADRID);
    }
}
