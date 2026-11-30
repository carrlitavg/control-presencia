package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalTime;

public record TimeSlot(LocalTime start, LocalTime end) {
    public static TimeSlot between(String start, String end) {
        return new TimeSlot(LocalTime.parse(start), LocalTime.parse(end));
    }

    public boolean crossesMidnight() {
        return end.isBefore(start);
    }
}
