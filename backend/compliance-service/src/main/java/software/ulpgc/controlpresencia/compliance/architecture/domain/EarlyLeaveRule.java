package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public class EarlyLeaveRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return planned.stream().anyMatch(period -> hasEnded(period, now) && leavesEarly(period, day.during(period)));
    }

    @Override
    public Incident incident() {
        return Incident.EarlyLeave;
    }

    private boolean hasEnded(PlannedPeriod period, ZonedDateTime now) {
        return period.toWorkPeriod().end().isBefore(now);
    }

    private boolean leavesEarly(PlannedPeriod period, ClockingDay attended) {
        return !attended.isEmpty() && !attended.isClockedIn() && attended.lastOut().isBefore(period.toWorkPeriod().end());
    }
}
