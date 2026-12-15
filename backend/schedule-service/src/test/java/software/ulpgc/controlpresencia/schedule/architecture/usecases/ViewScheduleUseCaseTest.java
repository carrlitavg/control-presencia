package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.FileScheduleStore;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewScheduleUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_stored_schedule() {
        FileScheduleStore store = new FileScheduleStore(folder);
        store.save("office", office());
        assertEquals("Oficina", new ViewScheduleUseCase(store).execute("office").name());
    }

    @Test
    void should_fail_when_the_schedule_does_not_exist() {
        assertThrows(ScheduleNotFoundException.class, () -> new ViewScheduleUseCase(new FileScheduleStore(folder)).execute("nope"));
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(TimeSlot.between("08:00", "15:00")), List.of());
    }
}
