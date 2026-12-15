package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.util.List;

public interface IncidentRule {
    boolean detects(List<PlannedPeriod> planned, ClockingDay day);

    Incident incident();
}
