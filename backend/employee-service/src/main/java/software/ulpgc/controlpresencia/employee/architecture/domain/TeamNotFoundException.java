package software.ulpgc.controlpresencia.employee.architecture.domain;

public class TeamNotFoundException extends RuntimeException {
    public TeamNotFoundException(String message) {
        super(message);
    }
}
