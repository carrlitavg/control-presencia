package software.ulpgc.controlpresencia.compliance.architecture.ports;

import java.time.LocalDate;

public interface AssignmentClient {
    String scheduleIdOf(String employeeId, LocalDate date);
}
