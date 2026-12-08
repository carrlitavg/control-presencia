package software.ulpgc.controlpresencia.assignment.architecture.domain;

public class ScheduleNotAssignedException extends RuntimeException {
    public ScheduleNotAssignedException(String message) {
        super(message);
    }
}
