package software.ulpgc.controlpresencia.clocking.architecture.model;

import java.time.ZonedDateTime;

public record Clocking(String id, String employeeId, ClockingType type, ZonedDateTime moment) {
    public static Clocking in(String id, String employeeId, ZonedDateTime moment) {
        return new Clocking(id, employeeId, ClockingType.In, moment);
    }

    public static Clocking out(String id, String employeeId, ZonedDateTime moment) {
        return new Clocking(id, employeeId, ClockingType.Out, moment);
    }
}
