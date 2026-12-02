package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.domain.HolidaysRule;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.time.LocalDate;
import java.util.Set;

public class AddHolidayUseCase {
    private final ScheduleStore store;

    public AddHolidayUseCase(ScheduleStore store) {
        this.store = store;
    }

    public ScheduleCalendar execute(String id, LocalDate date) {
        ScheduleCalendar calendar = store.load(id).add(new HolidaysRule(Set.of(date)));
        store.save(id, calendar);
        return calendar;
    }
}
