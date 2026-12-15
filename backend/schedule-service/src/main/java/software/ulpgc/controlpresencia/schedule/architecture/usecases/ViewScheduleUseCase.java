package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

public class ViewScheduleUseCase {
    private final ScheduleStore store;

    public ViewScheduleUseCase(ScheduleStore store) {
        this.store = store;
    }

    public ScheduleCalendar execute(String id) {
        return store.load(id);
    }
}
