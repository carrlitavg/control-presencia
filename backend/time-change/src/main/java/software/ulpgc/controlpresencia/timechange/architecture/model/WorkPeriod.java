package software.ulpgc.controlpresencia.timechange.architecture.model;

import software.ulpgc.controlpresencia.timechange.architecture.domain.InvalidWorkPeriodException;

import java.time.Duration;
import java.time.ZonedDateTime;

public record WorkPeriod(ZonedDateTime start, ZonedDateTime end) {
    public static WorkPeriod between(ZonedDateTime start, ZonedDateTime end) {
        if (end.isBefore(start)) {
            throw new InvalidWorkPeriodException("Work period ends before it starts: " + start + " - " + end);
        }
        return new WorkPeriod(start, end);
    }

    public Duration duration() {
        return Duration.between(start, end);
    }
}
