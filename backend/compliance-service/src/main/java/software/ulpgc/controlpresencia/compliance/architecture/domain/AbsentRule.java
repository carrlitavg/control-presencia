package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public class AbsentRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now) {
        return !planned.isEmpty() && day.isEmpty() && plannedStart(planned).isBefore(now);
    }

    @Override
    public Incident incident() {
        return Incident.Absent;
    }

    private ZonedDateTime plannedStart(List<PlannedPeriod> planned) {
        return planned.getFirst().toWorkPeriod().start();
    }
}
