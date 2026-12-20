package software.ulpgc.controlpresencia.clockingapp.architecture.ports;

import java.time.LocalDate;
import java.util.Optional;

public interface AssignmentClient {
    Optional<String> scheduleIdOf(String employeeId, LocalDate date);
}
