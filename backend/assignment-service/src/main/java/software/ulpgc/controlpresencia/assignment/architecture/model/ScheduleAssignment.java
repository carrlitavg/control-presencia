package software.ulpgc.controlpresencia.assignment.architecture.model;

import java.time.LocalDate;

public record ScheduleAssignment(String id, String scheduleId, String assigneeId, AssigneeType assigneeType, LocalDate since, LocalDate until) {
    public boolean isFor(String assigneeId) {
        return this.assigneeId.equals(assigneeId);
    }

    public boolean isBetween(LocalDate date) {
        return !date.isBefore(since) && !date.isAfter(until);
    }
}
