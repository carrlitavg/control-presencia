package software.ulpgc.controlpresencia.reportapp.architecture.ports;

import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;

import java.util.List;

public interface EmployeeClient {
    List<Employee> all();
}
