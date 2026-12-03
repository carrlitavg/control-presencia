package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

public class AddTeamMemberUseCase {
    private final TeamStore teams;
    private final EmployeeStore employees;

    public AddTeamMemberUseCase(TeamStore teams, EmployeeStore employees) {
        this.teams = teams;
        this.employees = employees;
    }

    public Team execute(String teamId, String employeeId) {
        checkEmployeeExists(employeeId);
        Team team = teams.load(teamId).add(employeeId);
        teams.save(team);
        return team;
    }

    private void checkEmployeeExists(String employeeId) {
        employees.load(employeeId);
    }
}
