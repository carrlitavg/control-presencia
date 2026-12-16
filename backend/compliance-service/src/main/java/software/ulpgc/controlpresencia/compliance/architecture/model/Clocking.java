package software.ulpgc.controlpresencia.compliance.architecture.model;

import java.time.LocalDate;
import java.time.ZonedDateTime;

public record Clocking(ClockingType type, ZonedDateTime moment) {
    public boolean isIn() {
        return type == ClockingType.In;
    }

    public boolean startsOn(LocalDate date) {
        return isIn() && moment.toLocalDate().equals(date);
    }
}
