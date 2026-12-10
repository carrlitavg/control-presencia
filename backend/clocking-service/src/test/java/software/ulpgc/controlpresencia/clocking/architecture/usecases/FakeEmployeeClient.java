package software.ulpgc.controlpresencia.clocking.architecture.usecases;

import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;

import java.util.Set;

public class FakeEmployeeClient implements EmployeeClient {
    private final Set<String> employees;

    public FakeEmployeeClient(Set<String> employees) {
        this.employees = employees;
    }

    @Override
    public boolean exists(String employeeId) {
        return employees.contains(employeeId);
    }
}
