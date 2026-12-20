package software.ulpgc.controlpresencia.scheduleapp.architecture.domain;

public class InvalidScheduleException extends RuntimeException {
    public InvalidScheduleException(String message) {
        super(message);
    }
}
