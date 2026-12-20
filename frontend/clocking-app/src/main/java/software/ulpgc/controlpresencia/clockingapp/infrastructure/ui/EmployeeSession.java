package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;

public class EmployeeSession {
    private Employee employee;

    public void enter(Employee employee) {
        this.employee = employee;
    }

    public Employee employee() {
        return employee;
    }
}
