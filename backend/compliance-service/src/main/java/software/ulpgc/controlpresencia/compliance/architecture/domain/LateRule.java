package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.List;

public class LateRule implements IncidentRule {
    private final Duration tolerance;

    public LateRule(Duration tolerance) {
        this.tolerance = tolerance;
    }

    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return planned.stream().anyMatch(period -> isLate(period, day.during(period)));
    }

    @Override
    public Incident incident() {
        return Incident.Late;
    }

    private boolean isLate(PlannedPeriod period, ClockingDay attended) {
        return !attended.isEmpty() && attended.firstIn().isAfter(deadline(period));
    }

    private ZonedDateTime deadline(PlannedPeriod period) {
        return period.toWorkPeriod().start().plus(tolerance);
    }
}
