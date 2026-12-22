package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.util.List;

public interface Schedule {
    List<TimeSlot> slotsOn(LocalDate date);
    boolean isComplete();
}
