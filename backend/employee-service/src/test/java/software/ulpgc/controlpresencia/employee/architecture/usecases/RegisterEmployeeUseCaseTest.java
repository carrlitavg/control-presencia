package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RegisterEmployeeUseCaseTest {
    @Test
    void should_save_the_employee_with_the_returned_id() {
        MemoryStore store = new MemoryStore();
        String id = new RegisterEmployeeUseCase(store).execute("Ana");
        assertEquals(new Employee(id, "Ana"), store.load(id));
    }

    @Test
    void should_give_different_ids_to_two_employees_with_the_same_name() {
        RegisterEmployeeUseCase useCase = new RegisterEmployeeUseCase(new MemoryStore());
        assertNotEquals(useCase.execute("Ana"), useCase.execute("Ana"));
    }

    private static class MemoryStore implements EmployeeStore {
        private final Map<String, Employee> employees = new HashMap<>();

        @Override
        public void save(Employee employee) {
            employees.put(employee.id(), employee);
        }

        @Override
        public Employee load(String id) {
            return employees.get(id);
        }

        @Override
        public List<Employee> loadAll() {
            return List.copyOf(employees.values());
        }
    }
}
