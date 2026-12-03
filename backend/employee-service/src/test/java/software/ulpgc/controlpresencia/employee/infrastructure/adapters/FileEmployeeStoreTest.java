package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileEmployeeStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_a_saved_employee() {
        FileEmployeeStore store = new FileEmployeeStore(folder);
        store.save(new Employee("e1", "Ana"));
        assertEquals(new Employee("e1", "Ana"), store.load("e1"));
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> new FileEmployeeStore(folder).load("nobody"));
    }
}
