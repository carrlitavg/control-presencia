package software.ulpgc.controlpresencia.clocking.architecture.domain;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
