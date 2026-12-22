package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.domain.NotClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClockOutUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);

    @Test
    void should_save_a_clocking_out_with_the_returned_id() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.in("c1", "e1", MORNING, "app"));
        String id = new ClockOutUseCase(store).execute("e1", AFTERNOON, "app");
        assertEquals(List.of(Clocking.in("c1", "e1", MORNING, "app"), Clocking.out(id, "e1", AFTERNOON, "app")), store.loadOf("e1"));
    }

    @Test
    void should_fail_if_the_employee_never_clocked_in() {
        assertThrows(NotClockedInException.class, () -> new ClockOutUseCase(new FakeClockingStore()).execute("e1", AFTERNOON, "app"));
    }

    @Test
    void should_fail_if_the_employee_already_clocked_out() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.in("c1", "e1", MORNING, "app"));
        store.save(Clocking.out("c2", "e1", AFTERNOON, "app"));
        assertThrows(NotClockedInException.class, () -> new ClockOutUseCase(store).execute("e1", AFTERNOON.plusHours(1), "app"));
    }
}
