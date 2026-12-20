package software.ulpgc.controlpresencia.clockingapp.architecture.domain;

public class RequestFailedException extends RuntimeException {
    public RequestFailedException(String message) {
        super(message);
    }
}
