package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewClockingHistoryUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);

    @Test
    void should_give_the_clockings_of_the_employee_in_order() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.out("c2", "e1", AFTERNOON, "app"));
        store.save(Clocking.in("c3", "e2", MORNING, "app"));
        store.save(Clocking.in("c1", "e1", MORNING, "app"));
        assertEquals(List.of(Clocking.in("c1", "e1", MORNING, "app"), Clocking.out("c2", "e1", AFTERNOON, "app")),
                new ViewClockingHistoryUseCase(store).execute("e1"));
    }

    @Test
    void should_give_an_empty_history_if_the_employee_never_clocked() {
        assertEquals(List.of(), new ViewClockingHistoryUseCase(new FakeClockingStore()).execute("e1"));
    }
}
