package software.ulpgc.controlpresencia.employee.architecture.ports;

import software.ulpgc.controlpresencia.employee.architecture.model.Employee;

import java.util.List;

public interface EmployeeStore {
    void save(Employee employee);
    Employee load(String id);
    List<Employee> loadAll();
}
