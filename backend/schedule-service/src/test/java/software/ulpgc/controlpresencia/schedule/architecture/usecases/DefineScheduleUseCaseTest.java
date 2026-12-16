package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.SqliteScheduleStore;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DefineScheduleUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_save_the_schedule_with_the_returned_id() {
        String id = new DefineScheduleUseCase(store()).execute(office());
        assertEquals(List.of(morning()), store().load(id).slotsOn(LocalDate.of(2026, 11, 30)));
    }

    @Test
    void two_schedules_should_have_different_ids() {
        assertNotEquals(useCase().execute(office()), useCase().execute(office()));
    }

    private DefineScheduleUseCase useCase() {
        return new DefineScheduleUseCase(store());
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
}
