package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public class PendingClockOutRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return day.isClockedIn() && planned.stream().allMatch(period -> hasEnded(period, now));
    }

    @Override
    public Incident incident() {
        return Incident.PendingClockOut;
    }

    private boolean hasEnded(PlannedPeriod period, ZonedDateTime now) {
        return period.toWorkPeriod().end().isBefore(now);
    }
}
