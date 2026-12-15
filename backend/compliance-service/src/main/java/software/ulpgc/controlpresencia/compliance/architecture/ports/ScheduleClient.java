package software.ulpgc.controlpresencia.compliance.architecture.ports;

import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public interface ScheduleClient {
    List<PlannedPeriod> plannedPeriodsOf(String scheduleId, LocalDate date, ZoneId zone);
}
