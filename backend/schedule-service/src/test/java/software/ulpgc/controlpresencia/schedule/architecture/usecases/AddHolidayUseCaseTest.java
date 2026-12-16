package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.SqliteScheduleStore;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AddHolidayUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_not_work_on_the_added_holiday() {
        String id = officeId();
        useCase().execute(id, christmas());
        assertEquals(List.of(), store().load(id).slotsOn(christmas()));
    }

    @Test
    void should_keep_working_on_other_days() {
        String id = officeId();
        useCase().execute(id, christmas());
        assertEquals(List.of(morning()), store().load(id).slotsOn(LocalDate.of(2026, 12, 24)));
    }

    @Test
    void should_fail_when_the_schedule_does_not_exist() {
        assertThrows(ScheduleNotFoundException.class, () -> useCase().execute("unknown", christmas()));
    }

    private AddHolidayUseCase useCase() {
        return new AddHolidayUseCase(store());
    }

    private String officeId() {
        return new DefineScheduleUseCase(store()).execute(office());
    }

    private SqliteScheduleStore store() {
        return new SqliteScheduleStore(folder.resolve("test.db"));
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(morning()), List.of());
    }

    private TimeSlot morning() {
        return TimeSlot.between("08:00", "15:00");
    }

    private LocalDate christmas() {
        return LocalDate.of(2026, 12, 25);
    }
}
