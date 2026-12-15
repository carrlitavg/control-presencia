package software.ulpgc.controlpresencia.compliance.architecture.domain;

public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
