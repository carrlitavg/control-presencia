package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.util.List;

public class PendingClockOutRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day) {
        return day.isPendingClockOut();
    }

    @Override
    public Incident incident() {
        return Incident.PendingClockOut;
    }
}
