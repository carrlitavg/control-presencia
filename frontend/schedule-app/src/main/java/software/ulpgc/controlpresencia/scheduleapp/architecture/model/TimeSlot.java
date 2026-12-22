package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import java.time.LocalTime;

public record TimeSlot(LocalTime start, LocalTime end) {
    public static final TimeSlot DAY_OFF = new TimeSlot(null, null);

    @Override
    public String toString() {
        return start + "-" + end;
    }
}
