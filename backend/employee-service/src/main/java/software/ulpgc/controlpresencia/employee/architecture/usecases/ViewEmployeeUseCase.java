package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

public class ViewEmployeeUseCase {
    private final EmployeeStore store;

    public ViewEmployeeUseCase(EmployeeStore store) {
        this.store = store;
    }

    public Employee execute(String id) {
        return store.load(id);
    }
}
