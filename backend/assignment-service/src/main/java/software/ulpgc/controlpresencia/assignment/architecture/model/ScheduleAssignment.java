package software.ulpgc.controlpresencia.assignment.architecture.model;

import java.time.LocalDate;

public record ScheduleAssignment(String id, String scheduleId, String assigneeId, AssigneeType assigneeType, LocalDate since) {
    public boolean isFor(String assigneeId) {
        return this.assigneeId.equals(assigneeId);
    }
}
