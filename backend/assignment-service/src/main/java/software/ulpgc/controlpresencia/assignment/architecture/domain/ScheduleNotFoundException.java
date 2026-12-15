package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class ScheduleNotFoundException extends RuntimeException {
    public ScheduleNotFoundException(String message) {
        super(message);
    }
}
