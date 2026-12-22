package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalTime;

public record TimeSlot(LocalTime start, LocalTime end) {
    public boolean isComplete() {
        return start != null && end != null;
    }
}
