package software.ulpgc.controlpresencia.scheduleapp.architecture.domain;

public class RequestFailedException extends RuntimeException {
    public RequestFailedException(String message) {
        super(message);
    }
}
