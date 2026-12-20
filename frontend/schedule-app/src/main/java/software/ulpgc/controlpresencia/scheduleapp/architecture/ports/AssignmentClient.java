package software.ulpgc.controlpresencia.scheduleapp.architecture.ports;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleAssignment;

import java.time.LocalDate;
import java.util.List;

public interface AssignmentClient {
    void assign(String scheduleId, String assigneeId, AssigneeType type, LocalDate since, LocalDate until);

    List<ScheduleAssignment> assignmentsOf(String assigneeId);

    void unassign(String assignmentId);
}
