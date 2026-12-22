package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.util.List;

public record ContinuousSchedule(TimeSlot slot) implements Schedule {
    @Override
    public List<TimeSlot> slotsOn(LocalDate date) {
        return List.of(slot);
    }

    @Override
    public boolean isComplete() {
        return slot != null && slot.isComplete();
    }
}
