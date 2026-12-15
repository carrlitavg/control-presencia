package software.ulpgc.controlpresencia.assignment.architecture.ports;

import java.util.List;

public interface EmployeeClient {
    boolean exists(String employeeId);
    boolean teamExists(String teamId);
    List<String> teamsOf(String employeeId);
}
