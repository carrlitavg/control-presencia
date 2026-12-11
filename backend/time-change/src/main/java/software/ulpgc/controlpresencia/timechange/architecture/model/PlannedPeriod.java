package software.ulpgc.controlpresencia.timechange.architecture.model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public record PlannedPeriod(LocalDate date, LocalTime start, LocalTime end, ZoneId zone) {
    public WorkPeriod toWorkPeriod() {
        return WorkPeriod.between(ZonedDateTime.of(date, start, zone), ZonedDateTime.of(endDate(), end, zone));
    }

    public Duration clockDuration() {
        return Duration.between(LocalDateTime.of(date, start), LocalDateTime.of(endDate(), end));
    }

    private LocalDate endDate() {
        if (end.isAfter(start)) {
            return date;
        }
        return date.plusDays(1);
    }
}
