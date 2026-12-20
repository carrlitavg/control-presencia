package software.ulpgc.controlpresencia.clockingapp.architecture.ports;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Clocking;

import java.time.ZoneId;
import java.util.List;

public interface ClockingClient {
    void clockIn(String employeeId, ZoneId zone);

    void clockOut(String employeeId, ZoneId zone);

    List<Clocking> historyOf(String employeeId);
}
