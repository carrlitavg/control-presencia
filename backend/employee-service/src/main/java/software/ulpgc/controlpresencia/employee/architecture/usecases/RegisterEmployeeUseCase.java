package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.util.UUID;

public class RegisterEmployeeUseCase {
    private final EmployeeStore store;

    public RegisterEmployeeUseCase(EmployeeStore store) {
        this.store = store;
    }

    public String execute(String name) {
        Employee employee = new Employee(UUID.randomUUID().toString(), name);
        store.save(employee);
        return employee.id();
    }
}
