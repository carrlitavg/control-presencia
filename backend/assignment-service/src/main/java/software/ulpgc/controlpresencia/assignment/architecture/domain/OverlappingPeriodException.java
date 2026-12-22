package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class OverlappingPeriodException extends RuntimeException {
    public OverlappingPeriodException(String message) {
        super(message);
    }
}
