package software.ulpgc.controlpresencia.employee;

import com.zaxxer.hikari.HikariDataSource;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;
import software.ulpgc.controlpresencia.employee.architecture.usecases.AddTeamMemberUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.CreateTeamUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.RegisterEmployeeUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewAllEmployeesUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewAllTeamsUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewEmployeeTeamsUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewEmployeeUseCase;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewTeamUseCase;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.PostgresEmployeeStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.PostgresTeamStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.AddTeamMemberEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.CreateTeamEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.RegisterEmployeeEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewAllEmployeesEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewAllTeamsEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewEmployeeEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewEmployeeTeamsEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewTeamEndPoint;

import javax.sql.DataSource;

public class Main {
    private static final DataSource database = database();

    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new RegisterEmployeeEndPoint(new RegisterEmployeeUseCase(employeeStore())),
                new ViewEmployeeEndPoint(new ViewEmployeeUseCase(employeeStore())),
                new ViewAllEmployeesEndPoint(new ViewAllEmployeesUseCase(employeeStore())),
                new ViewEmployeeTeamsEndPoint(new ViewEmployeeTeamsUseCase(teamStore(), employeeStore())),
                new CreateTeamEndPoint(new CreateTeamUseCase(teamStore())),
                new AddTeamMemberEndPoint(new AddTeamMemberUseCase(teamStore(), employeeStore())),
                new ViewTeamEndPoint(new ViewTeamUseCase(teamStore())),
                new ViewAllTeamsEndPoint(new ViewAllTeamsUseCase(teamStore()))
        ).start();
    }

    private static EmployeeStore employeeStore() {
        return new PostgresEmployeeStore(database);
    }

    private static TeamStore teamStore() {
        return new PostgresTeamStore(database);
    }

    private static DataSource database() {
        HikariDataSource database = new HikariDataSource();
        database.setJdbcUrl(System.getenv("DATABASE_URL"));
        return database;
    }
}
