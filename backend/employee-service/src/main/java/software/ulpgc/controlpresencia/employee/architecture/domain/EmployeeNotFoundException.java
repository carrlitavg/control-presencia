package software.ulpgc.controlpresencia.employee.architecture.domain;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
