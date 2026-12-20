package software.ulpgc.controlpresencia.reportapp.architecture.domain;

public class RequestFailedException extends RuntimeException {
    public RequestFailedException(String message) {
        super(message);
    }
}
