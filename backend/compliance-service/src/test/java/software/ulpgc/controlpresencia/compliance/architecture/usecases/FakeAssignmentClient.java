package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.compliance.architecture.ports.AssignmentClient;

import java.time.LocalDate;
import java.util.Set;

public class FakeAssignmentClient implements AssignmentClient {
    private final Set<String> assigned;

    public FakeAssignmentClient(Set<String> assigned) {
        this.assigned = assigned;
    }

    @Override
    public String scheduleIdOf(String employeeId, LocalDate date) {
        if (!assigned.contains(employeeId)) {
            throw new ScheduleNotAssignedException("No schedule assigned to " + employeeId);
        }
        return "s1";
    }
}
