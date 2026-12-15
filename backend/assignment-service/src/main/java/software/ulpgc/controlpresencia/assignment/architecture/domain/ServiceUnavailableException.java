package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
