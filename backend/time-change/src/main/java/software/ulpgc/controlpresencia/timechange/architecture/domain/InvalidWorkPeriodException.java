package software.ulpgc.controlpresencia.timechange.architecture.domain;

public class InvalidWorkPeriodException extends RuntimeException {
    public InvalidWorkPeriodException(String message) {
        super(message);
    }
}
