package software.ulpgc.controlpresencia.compliance.architecture.model;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

public record DailyReport(String employeeId, LocalDate date, boolean clockedIn, List<Incident> incidents, Duration worked, Duration balance, Duration timeChange) {
}
