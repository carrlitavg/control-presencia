package software.ulpgc.controlpresencia.clocking.architecture.model;

import java.time.ZonedDateTime;

public record Clocking(String id, String employeeId, ClockingType type, ZonedDateTime moment, String origin) {
    public static Clocking in(String id, String employeeId, ZonedDateTime moment, String origin) {
        return new Clocking(id, employeeId, ClockingType.In, moment, origin);
    }

    public static Clocking out(String id, String employeeId, ZonedDateTime moment, String origin) {
        return new Clocking(id, employeeId, ClockingType.Out, moment, origin);
    }
}
