package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class TeamNotFoundException extends RuntimeException {
    public TeamNotFoundException(String message) {
        super(message);
    }
}
