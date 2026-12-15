package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.util.List;

public class ViewAllEmployeesUseCase {
    private final EmployeeStore store;

    public ViewAllEmployeesUseCase(EmployeeStore store) {
        this.store = store;
    }

    public List<Employee> execute() {
        return store.loadAll();
    }
}
