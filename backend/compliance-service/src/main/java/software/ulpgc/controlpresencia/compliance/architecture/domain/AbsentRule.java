package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.util.List;

public class AbsentRule implements IncidentRule {
    @Override
    public boolean detects(List<PlannedPeriod> planned, ClockingDay day) {
        return !planned.isEmpty() && day.isEmpty();
    }

    @Override
    public Incident incident() {
        return Incident.Absent;
    }
}
