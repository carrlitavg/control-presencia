package software.ulpgc.controlpresencia.clockingapp.architecture.ports;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleClient {
    List<TimeSlot> slotsOf(String scheduleId, LocalDate date);
}
