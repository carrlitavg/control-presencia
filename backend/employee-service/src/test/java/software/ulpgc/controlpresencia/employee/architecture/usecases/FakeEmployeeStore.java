package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FakeEmployeeStore implements EmployeeStore {
    private final Map<String, Employee> employees = new LinkedHashMap<>();

    @Override
    public void save(Employee employee) {
        employees.put(employee.id(), employee);
    }

    @Override
    public Employee load(String id) {
        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee not found: " + id);
        }
        return employees.get(id);
    }

    @Override
    public List<Employee> loadAll() {
        return new ArrayList<>(employees.values());
    }
}
