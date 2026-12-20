package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import java.time.LocalTime;

public record TimeSlot(LocalTime start, LocalTime end) {
    @Override
    public String toString() {
        return start + "-" + end;
    }
}
