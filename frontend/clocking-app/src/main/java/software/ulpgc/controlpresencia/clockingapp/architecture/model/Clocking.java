package software.ulpgc.controlpresencia.clockingapp.architecture.model;

import java.time.ZonedDateTime;

public record Clocking(ClockingType type, ZonedDateTime moment, String origin) {
}
