package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllSchedulesUseCaseTest {
    @Test
    void should_return_every_stored_schedule_by_its_id() {
        FakeScheduleStore store = new FakeScheduleStore();
        store.save("office", office());
        assertEquals(Set.of("office"), new ViewAllSchedulesUseCase(store).execute().keySet());
    }

    @Test
    void should_return_nothing_when_there_are_no_schedules() {
        assertTrue(new ViewAllSchedulesUseCase(new FakeScheduleStore()).execute().isEmpty());
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00"))), List.of());
    }
}
