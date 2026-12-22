package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.util.List;

public record DayOff() implements Schedule {
    @Override
    public List<TimeSlot> slotsOn(LocalDate date) {
        return List.of();
    }

    @Override
    public boolean isComplete() {
        return true;
    }
}
