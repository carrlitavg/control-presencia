package software.ulpgc.controlpresencia.clockingapp.architecture.ports;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;

import java.util.List;

public interface EmployeeClient {
    List<Employee> all();

    List<String> teamsOf(String employeeId);
}
