package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public class AbsentRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return planned.stream().anyMatch(period -> hasStarted(period, now) && day.during(period).isEmpty());
    }

    @Override
    public Incident incident() {
        return Incident.Absent;
    }

    private boolean hasStarted(PlannedPeriod period, ZonedDateTime now) {
        return period.toWorkPeriod().start().isBefore(now);
    }
}
