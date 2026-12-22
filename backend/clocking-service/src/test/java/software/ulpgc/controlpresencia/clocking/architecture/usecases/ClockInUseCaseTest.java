package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clocking.architecture.domain.AlreadyClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ClockInUseCaseTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final ZonedDateTime AFTERNOON = MORNING.withHour(15);
    private static final ZonedDateTime NEXT_MORNING = MORNING.plusDays(1);

    @Test
    void should_save_a_clocking_in_with_the_returned_id() {
        FakeClockingStore store = new FakeClockingStore();
        String id = useCase(store).execute("e1", MORNING, "app");
        assertEquals(List.of(Clocking.in(id, "e1", MORNING, "app")), store.loadOf("e1"));
    }

    @Test
    void should_fail_if_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCase(new FakeClockingStore()).execute("e9", MORNING, "app"));
    }

    @Test
    void should_fail_if_the_employee_is_already_clocked_in() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.in("c1", "e1", MORNING, "app"));
        assertThrows(AlreadyClockedInException.class, () -> useCase(store).execute("e1", AFTERNOON, "app"));
    }

    @Test
    void should_let_clock_in_again_after_clocking_out() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.out("c2", "e1", AFTERNOON, "app"));
        store.save(Clocking.in("c1", "e1", MORNING, "app"));
        useCase(store).execute("e1", NEXT_MORNING, "app");
        assertEquals(3, store.loadOf("e1").size());
    }

    @Test
    void should_not_mind_the_clockings_of_other_employees() {
        FakeClockingStore store = new FakeClockingStore();
        store.save(Clocking.in("c1", "e2", MORNING, "app"));
        useCase(store).execute("e1", MORNING, "app");
        assertEquals(1, store.loadOf("e1").size());
    }

    private ClockInUseCase useCase(FakeClockingStore store) {
        return new ClockInUseCase(store, new FakeEmployeeClient(Set.of("e1", "e2")));
    }
}
