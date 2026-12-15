package software.ulpgc.controlpresencia.compliance.architecture.model;

import java.time.LocalDate;
import java.time.ZonedDateTime;

public record Clocking(ClockingType type, ZonedDateTime moment) {
    public static Clocking in(ZonedDateTime moment) {
        return new Clocking(ClockingType.In, moment);
    }

    public static Clocking out(ZonedDateTime moment) {
        return new Clocking(ClockingType.Out, moment);
    }

    public boolean isIn() {
        return type == ClockingType.In;
    }

    public boolean startsOn(LocalDate date) {
        return isIn() && moment.toLocalDate().equals(date);
    }
}
