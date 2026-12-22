package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.ZonedDateTime;
import java.util.List;

public interface IncidentRule {
    boolean detects(List<PlannedPeriod> planned, ClockingDay day, ZonedDateTime now);

    Incident incident();
}
