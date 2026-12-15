package software.ulpgc.controlpresencia.clocking.architecture.domain;

public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
