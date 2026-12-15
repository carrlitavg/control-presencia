package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewEmployeeUseCaseTest {
    @Test
    void should_return_the_stored_employee() {
        assertEquals(new Employee("e1", "Ana"), new ViewEmployeeUseCase(new AnaStore()).execute("e1"));
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> new ViewEmployeeUseCase(new AnaStore()).execute("nobody"));
    }

    private static class AnaStore implements EmployeeStore {
        @Override
        public void save(Employee employee) {
        }

        @Override
        public Employee load(String id) {
            if (!id.equals("e1")) {
                throw new EmployeeNotFoundException("Employee not found: " + id);
            }
            return new Employee("e1", "Ana");
        }

        @Override
        public List<Employee> loadAll() {
            return List.of(new Employee("e1", "Ana"));
        }
    }
}
