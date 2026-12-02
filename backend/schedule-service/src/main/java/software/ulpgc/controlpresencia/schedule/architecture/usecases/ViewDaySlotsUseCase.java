package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.time.LocalDate;
import java.util.List;

public class ViewDaySlotsUseCase {
    private final ScheduleStore store;

    public ViewDaySlotsUseCase(ScheduleStore store) {
        this.store = store;
    }

    public List<TimeSlot> execute(String id, LocalDate date) {
        return store.load(id).slotsOn(date);
    }
}
