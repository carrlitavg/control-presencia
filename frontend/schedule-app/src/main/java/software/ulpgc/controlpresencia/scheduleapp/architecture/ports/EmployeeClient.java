package software.ulpgc.controlpresencia.scheduleapp.architecture.ports;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Team;

import java.util.List;

public interface EmployeeClient {
    List<Employee> all();

    void register(String name);

    List<Team> teams();

    void createTeam(String name);

    void addMember(String teamId, String employeeId);
}
