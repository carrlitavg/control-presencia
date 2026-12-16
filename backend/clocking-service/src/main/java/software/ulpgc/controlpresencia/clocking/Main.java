package software.ulpgc.controlpresencia.clocking;

import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;
import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockInUseCase;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockOutUseCase;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ViewClockingHistoryUseCase;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.SqliteClockingStore;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ClockInEndPoint;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ClockOutEndPoint;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ViewClockingHistoryEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new ClockInEndPoint(new ClockInUseCase(store(), employeeClient(args[2]))),
                new ClockOutEndPoint(new ClockOutUseCase(store())),
                new ViewClockingHistoryEndPoint(new ViewClockingHistoryUseCase(store()))
        ).start();
    }

    private static ClockingStore store() {
        return new SqliteClockingStore(Path.of("clocking.db"));
    }

    private static EmployeeClient employeeClient(String address) {
        return new HttpEmployeeClient(address);
    }
}
