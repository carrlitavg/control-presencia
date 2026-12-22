package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.model.ContinuousSchedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DefineScheduleUseCaseTest {
    private final FakeScheduleStore store = new FakeScheduleStore();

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

    private FakeScheduleStore store() {
        return store;
    }

    private ScheduleCalendar office() {
        return new ScheduleCalendar("Oficina", new ContinuousSchedule(morning()), List.of());
    }

    private TimeSlot morning() {
        return new TimeSlot(LocalTime.parse("08:00"), LocalTime.parse("15:00"));
    }
}
