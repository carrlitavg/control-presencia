package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class FakeEmployeeClient implements EmployeeClient {
    private final Set<String> employees;
    private final Map<String, Set<String>> teams;

    public FakeEmployeeClient(Set<String> employees, Map<String, Set<String>> teams) {
        this.employees = employees;
        this.teams = teams;
    }

    @Override
    public boolean exists(String employeeId) {
        return employees.contains(employeeId);
    }

    @Override
    public boolean teamExists(String teamId) {
        return teams.containsKey(teamId);
    }

    @Override
    public List<String> teamsOf(String employeeId) {
        return teams.keySet().stream()
                .filter(teamId -> teams.get(teamId).contains(employeeId))
                .toList();
    }
}
