package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteEmployeeStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_a_saved_employee() {
        SqliteEmployeeStore store = new SqliteEmployeeStore(folder.resolve("test.db"));
        store.save(new Employee("e1", "Ana"));
        assertEquals(new Employee("e1", "Ana"), store.load("e1"));
    }

    @Test
    void should_load_all_saved_employees() {
        SqliteEmployeeStore store = new SqliteEmployeeStore(folder.resolve("test.db"));
        store.save(new Employee("e1", "Ana"));
        store.save(new Employee("e2", "Luis"));
        assertEquals(2, store.loadAll().size());
    }

    @Test
    void should_load_no_employees_when_nothing_was_saved() {
        assertEquals(List.of(), new SqliteEmployeeStore(folder.resolve("empty")).loadAll());
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> new SqliteEmployeeStore(folder.resolve("test.db")).load("nobody"));
    }
}
