package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.ports.EmployeeClient;

import java.util.List;

public class FakeEmployeeClient implements EmployeeClient {
    private final List<String> employeeIds;

    public FakeEmployeeClient(List<String> employeeIds) {
        this.employeeIds = employeeIds;
    }

    @Override
    public List<String> employeeIds() {
        return employeeIds;
    }
}
