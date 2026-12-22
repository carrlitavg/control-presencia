package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewScheduleUseCaseTest {
    @Test
    void should_return_the_stored_schedule() {
        FakeScheduleStore store = new FakeScheduleStore();
        store.save("office", office());
        assertEquals("Oficina", new ViewScheduleUseCase(store).execute("office").name());
    }

    @Test
    void should_fail_when_the_schedule_does_not_exist() {
        assertThrows(ScheduleNotFoundException.class, () -> new ViewScheduleUseCase(new FakeScheduleStore()).execute("nope"));
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00"))), List.of());
    }
}
