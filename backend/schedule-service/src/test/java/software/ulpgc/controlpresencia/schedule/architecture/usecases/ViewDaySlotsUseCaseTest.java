package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.DaysOfWeekRule;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.SqliteScheduleStore;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static java.time.DayOfWeek.*;
import static org.junit.jupiter.api.Assertions.*;

class ViewDaySlotsUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_give_the_slots_of_a_working_day() {
        assertEquals(List.of(morning()), useCase().execute(officeId(), LocalDate.of(2026, 11, 30)));
    }

    @Test
    void should_give_no_slots_on_a_day_off() {
        assertEquals(List.of(), useCase().execute(officeId(), LocalDate.of(2026, 12, 6)));
    }

    @Test
    void should_fail_when_the_schedule_does_not_exist() {
        assertThrows(ScheduleNotFoundException.class, () -> useCase().execute("unknown", LocalDate.of(2026, 11, 30)));
    }

    private ViewDaySlotsUseCase useCase() {
        return new ViewDaySlotsUseCase(store());
    }

    private String officeId() {
        return new DefineScheduleUseCase(store()).execute(office());
    }

    private SqliteScheduleStore store() {
        return new SqliteScheduleStore(folder.resolve("test.db"));
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(morning()),
                List.of(new DaysOfWeekRule(Set.of(MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY))));
    }

    private TimeSlot morning() {
        return TimeSlot.between("08:00", "15:00");
    }
}
