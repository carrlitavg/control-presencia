package software.ulpgc.controlpresencia.employee;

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
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteEmployeeStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteTeamStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.AddTeamMemberEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.CreateTeamEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.RegisterEmployeeEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewAllEmployeesEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewAllTeamsEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewEmployeeEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewEmployeeTeamsEndPoint;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints.ViewTeamEndPoint;

import java.nio.file.Path;

public class Main {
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
        return new SqliteEmployeeStore(Path.of("employee.db"));
    }

    private static TeamStore teamStore() {
        return new SqliteTeamStore(Path.of("employee.db"));
    }
}
