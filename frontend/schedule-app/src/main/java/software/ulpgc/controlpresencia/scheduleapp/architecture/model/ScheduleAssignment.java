package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import java.time.LocalDate;

public record ScheduleAssignment(String id, String scheduleId, String assigneeId, LocalDate since, LocalDate until) {
}
