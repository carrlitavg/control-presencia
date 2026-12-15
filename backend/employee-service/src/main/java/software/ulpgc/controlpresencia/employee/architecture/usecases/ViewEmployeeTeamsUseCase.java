package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.util.List;

public class ViewEmployeeTeamsUseCase {
    private final TeamStore teams;
    private final EmployeeStore employees;

    public ViewEmployeeTeamsUseCase(TeamStore teams, EmployeeStore employees) {
        this.teams = teams;
        this.employees = employees;
    }

    public List<Team> execute(String employeeId) {
        checkEmployeeExists(employeeId);
        return teams.loadAll().stream()
                .filter(team -> team.hasMember(employeeId))
                .toList();
    }

    private void checkEmployeeExists(String employeeId) {
        employees.load(employeeId);
    }
}
