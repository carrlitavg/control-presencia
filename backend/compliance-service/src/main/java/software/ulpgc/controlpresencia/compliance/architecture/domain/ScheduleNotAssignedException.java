package software.ulpgc.controlpresencia.compliance.architecture.domain;

public class ScheduleNotAssignedException extends RuntimeException {
    public ScheduleNotAssignedException(String message) {
        super(message);
    }
}
