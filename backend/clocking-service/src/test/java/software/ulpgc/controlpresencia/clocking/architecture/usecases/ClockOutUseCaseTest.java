package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.domain.NotClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClockOutUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);

    @Test
    void should_save_a_clocking_out_with_the_returned_id() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.in("c1", "e1", MORNING));
        String id = new ClockOutUseCase(store).execute("e1", AFTERNOON);
        assertEquals(List.of(Clocking.in("c1", "e1", MORNING), Clocking.out(id, "e1", AFTERNOON)), store.loadAll());
    }

    @Test
    void should_fail_if_the_employee_never_clocked_in() {
        assertThrows(NotClockedInException.class, () -> new ClockOutUseCase(new MemoryStore()).execute("e1", AFTERNOON));
    }

    @Test
    void should_fail_if_the_employee_already_clocked_out() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.in("c1", "e1", MORNING));
        store.save(Clocking.out("c2", "e1", AFTERNOON));
        assertThrows(NotClockedInException.class, () -> new ClockOutUseCase(store).execute("e1", AFTERNOON.plusHours(1)));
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
