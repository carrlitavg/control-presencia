package software.ulpgc.controlpresencia.assignment;

import com.zaxxer.hikari.HikariDataSource;
import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.AssignScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.UnassignScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewAssignedScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewAllScheduleAssignmentsUseCase;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.PostgresScheduleAssignmentStore;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.HttpScheduleClient;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.AssignScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.UnassignScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.ViewAssignedScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.ViewAllScheduleAssignmentsEndPoint;

import javax.sql.DataSource;

public class Main {
    private static final DataSource database = database();

    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new AssignScheduleEndPoint(new AssignScheduleUseCase(store(), scheduleClient(args[2]), employeeClient(args[3]))),
                new ViewAllScheduleAssignmentsEndPoint(new ViewAllScheduleAssignmentsUseCase(store())),
                new UnassignScheduleEndPoint(new UnassignScheduleUseCase(store())),
                new ViewAssignedScheduleEndPoint(new ViewAssignedScheduleUseCase(store(), employeeClient(args[3])))
        ).start();
    }

    private static ScheduleAssignmentStore store() {
        return new PostgresScheduleAssignmentStore(database);
    }

    private static ScheduleClient scheduleClient(String address) {
        return new HttpScheduleClient(address);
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
