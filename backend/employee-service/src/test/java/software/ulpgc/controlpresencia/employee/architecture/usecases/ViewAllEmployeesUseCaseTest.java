package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllEmployeesUseCaseTest {
    @Test
    void should_return_every_stored_employee() {
        FakeEmployeeStore store = new FakeEmployeeStore();
        store.save(new Employee("e1", "Ana"));
        assertEquals(List.of(new Employee("e1", "Ana")), new ViewAllEmployeesUseCase(store).execute());
    }

    @Test
    void should_return_an_empty_list_when_there_are_no_employees() {
        assertEquals(List.of(), new ViewAllEmployeesUseCase(new FakeEmployeeStore()).execute());
    }
}
