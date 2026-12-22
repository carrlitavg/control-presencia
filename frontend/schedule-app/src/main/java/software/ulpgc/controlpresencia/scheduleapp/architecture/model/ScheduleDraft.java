package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public record ScheduleDraft(String name, ScheduleType type, List<TimeSlot> slots, LocalDate shiftStart, Set<DayOfWeek> days, Set<LocalDate> holidays) {
    public ScheduleDraft {
        if (name.isBlank()) {
            throw new InvalidScheduleException("El horario necesita un nombre");
        }
        if (type == ScheduleType.Continuous && slots.size() != 1) {
            throw new InvalidScheduleException("Un horario corrido lleva una franja");
        }
        if (type == ScheduleType.Split && slots.size() != 2) {
            throw new InvalidScheduleException("Un horario partido lleva dos franjas");
        }
        if (type == ScheduleType.Shift && slots.isEmpty()) {
            throw new InvalidScheduleException("Un horario de turnos lleva al menos un día en la rotación");
        }
    }
}
