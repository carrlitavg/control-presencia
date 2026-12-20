package software.ulpgc.controlpresencia.scheduleapp.architecture.ports;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleClient {
    List<Schedule> all();

    void define(ScheduleDraft draft);

    List<TimeSlot> slotsOf(String scheduleId, LocalDate date);

    void addHoliday(String scheduleId, LocalDate date);
}
