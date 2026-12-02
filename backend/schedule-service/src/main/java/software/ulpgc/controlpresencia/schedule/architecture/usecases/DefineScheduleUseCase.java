package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.util.UUID;

public class DefineScheduleUseCase {
    private final ScheduleStore store;

    public DefineScheduleUseCase(ScheduleStore store) {
        this.store = store;
    }

    public String execute(ScheduleCalendar calendar) {
        String id = UUID.randomUUID().toString();
        store.save(id, calendar);
        return id;
    }
}
