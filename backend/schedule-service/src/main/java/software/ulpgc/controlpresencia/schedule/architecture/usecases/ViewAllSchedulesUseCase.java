package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.util.Map;

public class ViewAllSchedulesUseCase {
    private final ScheduleStore store;

    public ViewAllSchedulesUseCase(ScheduleStore store) {
        this.store = store;
    }

    public Map<String, ScheduleCalendar> execute() {
        return store.loadAll();
    }
}
