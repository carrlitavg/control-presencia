package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.domain.AlreadyClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ClockInUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);
    private static final ZonedDateTime NEXT_MORNING = MORNING.plusDays(1);

    @Test
    void should_save_a_clocking_in_with_the_returned_id() {
        MemoryStore store = new MemoryStore();
        String id = useCase(store).execute("e1", MORNING);
        assertEquals(List.of(Clocking.in(id, "e1", MORNING)), store.loadAll());
    }

    @Test
    void should_fail_if_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCase(new MemoryStore()).execute("e9", MORNING));
    }

    @Test
    void should_fail_if_the_employee_is_already_clocked_in() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.in("c1", "e1", MORNING));
        assertThrows(AlreadyClockedInException.class, () -> useCase(store).execute("e1", AFTERNOON));
    }

    @Test
    void should_let_clock_in_again_after_clocking_out() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.out("c2", "e1", AFTERNOON));
        store.save(Clocking.in("c1", "e1", MORNING));
        useCase(store).execute("e1", NEXT_MORNING);
        assertEquals(3, store.loadAll().size());
    }

    @Test
    void should_not_mind_the_clockings_of_other_employees() {
        MemoryStore store = new MemoryStore();
        store.save(Clocking.in("c1", "e2", MORNING));
        useCase(store).execute("e1", MORNING);
        assertEquals(2, store.loadAll().size());
    }

    private ClockInUseCase useCase(MemoryStore store) {
        return new ClockInUseCase(store, new FakeEmployeeClient(Set.of("e1", "e2")));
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
