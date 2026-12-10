package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.domain.AlreadyClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;
import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;

import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.UUID;

public class ClockInUseCase {
    private final ClockingStore store;
    private final EmployeeClient employeeClient;

    public ClockInUseCase(ClockingStore store, EmployeeClient employeeClient) {
        this.store = store;
        this.employeeClient = employeeClient;
    }

    public String execute(String employeeId, ZonedDateTime moment) {
        checkEmployeeExists(employeeId);
        checkNotClockedIn(employeeId);
        Clocking clocking = Clocking.in(UUID.randomUUID().toString(), employeeId, moment);
        store.save(clocking);
        return clocking.id();
    }

    private void checkEmployeeExists(String employeeId) {
        if (!employeeClient.exists(employeeId)) {
            throw new EmployeeNotFoundException("Employee not found: " + employeeId);
        }
    }

    private void checkNotClockedIn(String employeeId) {
        if (isClockedIn(employeeId)) {
            throw new AlreadyClockedInException("Employee already clocked in: " + employeeId);
        }
    }

    private boolean isClockedIn(String employeeId) {
        return store.loadAll().stream()
                .filter(clocking -> clocking.employeeId().equals(employeeId))
                .max(Comparator.comparing(Clocking::moment))
                .map(clocking -> clocking.type() == ClockingType.In)
                .orElse(false);
    }
}
