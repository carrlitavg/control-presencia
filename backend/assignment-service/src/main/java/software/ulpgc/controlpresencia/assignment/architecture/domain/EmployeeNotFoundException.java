package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
