package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteEmployeeStore;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllEmployeesUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_every_stored_employee() {
        SqliteEmployeeStore store = new SqliteEmployeeStore(folder.resolve("test.db"));
        store.save(new Employee("e1", "Ana"));
        assertEquals(List.of(new Employee("e1", "Ana")), new ViewAllEmployeesUseCase(store).execute());
    }

    @Test
    void should_return_an_empty_list_when_there_are_no_employees() {
        assertEquals(List.of(), new ViewAllEmployeesUseCase(new SqliteEmployeeStore(folder.resolve("test.db"))).execute());
    }
}
