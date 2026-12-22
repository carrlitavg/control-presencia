package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.AssignmentClient;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ScheduleClient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

public class ClockingMessage {
    private final AssignmentClient assignments;
    private final ScheduleClient schedules;
    private final ZoneId zone;

    public ClockingMessage(AssignmentClient assignments, ScheduleClient schedules, ZoneId zone) {
        this.assignments = assignments;
        this.schedules = schedules;
        this.zone = zone;
    }

    public String welcome(Employee employee) {
        return greeting() + ", " + employee.name() + ". Entrada a las " + now() + ".";
    }

    public String goodbye(Employee employee) {
        return "Hasta luego, " + employee.name() + ". Salida a las " + now() + ".";
    }

    public String today(Employee employee) {
        return assignments.scheduleIdOf(employee.id(), LocalDate.now(zone))
                .map(this::slotsOf)
                .orElse("Hoy no tienes horario asignado.");
    }

    private String greeting() {
        if (LocalTime.now(zone).getHour() < 14) {
            return "Buenos días";
        }
        if (LocalTime.now(zone).getHour() < 21) {
            return "Buenas tardes";
        }
        return "Buenas noches";
    }

    private LocalTime now() {
        return LocalTime.now(zone).truncatedTo(ChronoUnit.MINUTES);
    }

    private String slotsOf(String scheduleId) {
        List<TimeSlot> slots = schedules.slotsOf(scheduleId, LocalDate.now(zone));
        if (slots.isEmpty()) {
            return "Hoy libras.";
        }
        return "Hoy te toca " + slots.stream().map(TimeSlot::toString).collect(Collectors.joining(" y ")) + ".";
    }
}
