package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.util.ArrayList;
import java.util.List;

public class FakeClockingStore implements ClockingStore {
    private final List<Clocking> clockings = new ArrayList<>();

    @Override
    public void save(Clocking clocking) {
        clockings.add(clocking);
    }

    @Override
    public List<Clocking> loadOf(String employeeId) {
        return clockings.stream()
                .filter(clocking -> clocking.employeeId().equals(employeeId))
                .toList();
    }
}
