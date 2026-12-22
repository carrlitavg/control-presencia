package software.ulpgc.controlpresencia.clocking;

import com.zaxxer.hikari.HikariDataSource;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;
import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockInUseCase;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockOutUseCase;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ViewClockingHistoryUseCase;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.PostgresClockingStore;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ClockInEndPoint;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ClockOutEndPoint;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints.ViewClockingHistoryEndPoint;

import javax.sql.DataSource;

public class Main {
    private static final DataSource database = database();

    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new ClockInEndPoint(new ClockInUseCase(store(), employeeClient(args[2]))),
                new ClockOutEndPoint(new ClockOutUseCase(store())),
                new ViewClockingHistoryEndPoint(new ViewClockingHistoryUseCase(store()))
        ).start();
    }

    private static ClockingStore store() {
        return new PostgresClockingStore(database);
    }

    private static EmployeeClient employeeClient(String address) {
        return new HttpEmployeeClient(address);
    }

    private static DataSource database() {
        HikariDataSource database = new HikariDataSource();
        database.setJdbcUrl(System.getenv("DATABASE_URL"));
        return database;
    }
}
