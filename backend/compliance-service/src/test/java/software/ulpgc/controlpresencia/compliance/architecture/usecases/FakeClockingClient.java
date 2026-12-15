package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ClockingClient;

import java.util.List;

public class FakeClockingClient implements ClockingClient {
    private final List<Clocking> history;

    public FakeClockingClient(List<Clocking> history) {
        this.history = history;
    }

    @Override
    public List<Clocking> historyOf(String employeeId) {
        return history;
    }
}
