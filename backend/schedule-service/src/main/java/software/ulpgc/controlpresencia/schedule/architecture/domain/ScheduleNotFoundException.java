package software.ulpgc.controlpresencia.schedule.architecture.domain;

public class ScheduleNotFoundException extends RuntimeException {
    public ScheduleNotFoundException(String message) {
        super(message);
    }
}
