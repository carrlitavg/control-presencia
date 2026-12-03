package software.ulpgc.controlpresencia.employee.architecture.ports;

import software.ulpgc.controlpresencia.employee.architecture.model.Employee;

public interface EmployeeStore {
    void save(Employee employee);
    Employee load(String id);
}
