package software.ulpgc.controlpresencia.timechange.architecture.model;

import java.time.Duration;
import java.time.ZonedDateTime;

public record WorkPeriod(ZonedDateTime start, ZonedDateTime end) {
    public static WorkPeriod between(ZonedDateTime start, ZonedDateTime end) {
        return new WorkPeriod(start, end);
    }

    public Duration duration() {
        return Duration.between(start, end);
    }
}
