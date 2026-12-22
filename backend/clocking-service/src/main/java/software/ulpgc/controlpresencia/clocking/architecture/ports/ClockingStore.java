package software.ulpgc.controlpresencia.clocking.architecture.ports;

import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.util.List;

public interface ClockingStore {
    void save(Clocking clocking);
    List<Clocking> loadOf(String employeeId);
}
