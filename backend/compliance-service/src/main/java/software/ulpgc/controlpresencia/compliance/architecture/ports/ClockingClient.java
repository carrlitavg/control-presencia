package software.ulpgc.controlpresencia.compliance.architecture.ports;

import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;

import java.util.List;

public interface ClockingClient {
    List<Clocking> historyOf(String employeeId);
}
