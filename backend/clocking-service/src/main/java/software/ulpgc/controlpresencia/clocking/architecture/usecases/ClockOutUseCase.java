package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.domain.ClockingHistory;
import software.ulpgc.controlpresencia.clocking.architecture.domain.NotClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.time.ZonedDateTime;
import java.util.UUID;

public class ClockOutUseCase {
    private final ClockingStore store;

    public ClockOutUseCase(ClockingStore store) {
        this.store = store;
    }

    public String execute(String employeeId, ZonedDateTime moment, String origin) {
        checkClockedIn(employeeId);
        Clocking clocking = Clocking.out(UUID.randomUUID().toString(), employeeId, moment, origin);
        store.save(clocking);
        return clocking.id();
    }

    private void checkClockedIn(String employeeId) {
        if (!historyOf(employeeId).isClockedIn()) {
            throw new NotClockedInException("Employee not clocked in: " + employeeId);
        }
    }

    private ClockingHistory historyOf(String employeeId) {
        return ClockingHistory.of(store.loadOf(employeeId));
    }
}
