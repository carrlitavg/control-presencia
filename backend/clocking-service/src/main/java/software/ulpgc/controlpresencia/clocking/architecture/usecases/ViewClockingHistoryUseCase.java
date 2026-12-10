package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.domain.ClockingHistory;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.util.List;

public class ViewClockingHistoryUseCase {
    private final ClockingStore store;

    public ViewClockingHistoryUseCase(ClockingStore store) {
        this.store = store;
    }

    public List<Clocking> execute(String employeeId) {
        return ClockingHistory.of(employeeId, store.loadAll()).clockings();
    }
}
