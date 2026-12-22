package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public class EarlyLeaveRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return !planned.isEmpty() && !day.isEmpty() && !day.isClockedIn()
                && plannedEnd(planned).isBefore(now) && day.lastOut().isBefore(plannedEnd(planned));
    }

    @Override
    public Incident incident() {
        return Incident.EarlyLeave;
    }

    private ZonedDateTime plannedEnd(List<PlannedPeriod> planned) {
        return planned.getLast().toWorkPeriod().end();
    }
}
