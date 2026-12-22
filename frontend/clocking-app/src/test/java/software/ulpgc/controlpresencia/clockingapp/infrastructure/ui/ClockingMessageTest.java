package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.TimeSlot;

import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClockingMessageTest {
    private static final Employee ANA = new Employee("e1", "Ana");
    private static final TimeSlot MORNING = new TimeSlot(LocalTime.of(8, 0), LocalTime.of(13, 0));
    private static final TimeSlot AFTERNOON = new TimeSlot(LocalTime.of(16, 0), LocalTime.of(19, 0));

    @Test
    void should_say_the_slots_of_today() {
        assertEquals("Hoy te toca 08:00-13:00 y 16:00-19:00.", message(Optional.of("s1"), List.of(MORNING, AFTERNOON)).today(ANA));
    }

    @Test
    void should_say_that_today_is_a_day_off() {
        assertEquals("Hoy libras.", message(Optional.of("s1"), List.of()).today(ANA));
    }

    @Test
    void should_say_that_there_is_no_schedule() {
        assertEquals("Hoy no tienes horario asignado.", message(Optional.empty(), List.of()).today(ANA));
    }

    private ClockingMessage message(Optional<String> scheduleId, List<TimeSlot> slots) {
        return new ClockingMessage((employeeId, date) -> scheduleId, (id, date) -> slots, ZoneId.of("Atlantic/Canary"));
    }
}
