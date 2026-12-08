package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class DateOutOfPeriodException extends RuntimeException {
    public DateOutOfPeriodException(String message) {
        super(message);
    }
}
