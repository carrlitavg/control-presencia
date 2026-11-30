package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.util.List;

public record SplitSchedule(TimeSlot first, TimeSlot second) implements Schedule {
    @Override
    public List<TimeSlot> slotsOn(LocalDate date) {
        return List.of(first, second);
    }
}
