package software.ulpgc.controlpresencia.clockingapp.architecture.model;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public record Clocking(ClockingType type, ZonedDateTime moment) {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public String toString() {
        return type + "  " + moment.format(FORMAT);
    }
}
