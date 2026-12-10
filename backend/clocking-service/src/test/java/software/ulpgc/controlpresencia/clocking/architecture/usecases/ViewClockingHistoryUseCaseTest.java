package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewClockingHistoryUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);

    @Test
    void should_give_the_clockings_of_the_employee_in_order() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.out("c2", "e1", AFTERNOON));
        store.save(Clocking.in("c3", "e2", MORNING));
        store.save(Clocking.in("c1", "e1", MORNING));
        assertEquals(List.of(Clocking.in("c1", "e1", MORNING), Clocking.out("c2", "e1", AFTERNOON)),
                new ViewClockingHistoryUseCase(store).execute("e1"));
    }

    @Test
    void should_give_an_empty_history_if_the_employee_never_clocked() {
        assertEquals(List.of(), new ViewClockingHistoryUseCase(new MemoryStore()).execute("e1"));
    }

    private static class MemoryStore implements ClockingStore {
        private final List<Clocking> clockings = new ArrayList<>();

        @Override
        public void save(Clocking clocking) {
            clockings.add(clocking);
        }

        @Override
        public List<Clocking> loadAll() {
            return new ArrayList<>(clockings);
        }
    }
}
