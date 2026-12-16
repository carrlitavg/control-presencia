package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.SqliteScheduleStore;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllSchedulesUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_every_stored_schedule_by_its_id() {
        SqliteScheduleStore store = new SqliteScheduleStore(folder.resolve("test.db"));
        store.save("office", office());
        assertEquals(Set.of("office"), new ViewAllSchedulesUseCase(store).execute().keySet());
    }

    @Test
    void should_return_nothing_when_there_are_no_schedules() {
        assertTrue(new ViewAllSchedulesUseCase(new SqliteScheduleStore(folder.resolve("test.db"))).execute().isEmpty());
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(TimeSlot.between("08:00", "15:00")), List.of());
    }
}
