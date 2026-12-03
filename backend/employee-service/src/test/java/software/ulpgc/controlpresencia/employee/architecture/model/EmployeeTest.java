package software.ulpgc.controlpresencia.employee.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    void should_keep_its_id_and_name() {
        Employee employee = new Employee("e1", "Ana");
        assertEquals("e1", employee.id());
        assertEquals("Ana", employee.name());
    }

    @Test
    void should_be_equal_to_another_employee_with_the_same_data() {
        assertEquals(new Employee("e1", "Ana"), new Employee("e1", "Ana"));
    }
}
