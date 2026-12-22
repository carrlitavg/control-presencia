package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.domain.AlreadyClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.ClockingHistory;
import software.ulpgc.controlpresencia.clocking.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;
import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;

import java.time.ZonedDateTime;
import java.util.UUID;

public class ClockInUseCase {
    private final ClockingStore store;
    private final EmployeeClient employeeClient;

    public ClockInUseCase(ClockingStore store, EmployeeClient employeeClient) {
        this.store = store;
        this.employeeClient = employeeClient;
    }

    public String execute(String employeeId, ZonedDateTime moment, String origin) {
        checkEmployeeExists(employeeId);
        checkNotClockedIn(employeeId);
        Clocking clocking = Clocking.in(UUID.randomUUID().toString(), employeeId, moment, origin);
        store.save(clocking);
        return clocking.id();
    }

    private void checkEmployeeExists(String employeeId) {
        if (!employeeClient.exists(employeeId)) {
            throw new EmployeeNotFoundException("Employee not found: " + employeeId);
        }
    }

    private void checkNotClockedIn(String employeeId) {
        if (historyOf(employeeId).isClockedIn()) {
            throw new AlreadyClockedInException("Employee already clocked in: " + employeeId);
        }
    }

    private ClockingHistory historyOf(String employeeId) {
        return ClockingHistory.of(store.loadOf(employeeId));
    }
}
