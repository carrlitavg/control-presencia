package software.ulpgc.controlpresencia.schedule.architecture.usecases;

import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.util.LinkedHashMap;
import java.util.Map;

public class FakeScheduleStore implements ScheduleStore {
    private final Map<String, ScheduleCalendar> calendars = new LinkedHashMap<>();

    @Override
    public void save(String id, ScheduleCalendar calendar) {
        calendars.put(id, calendar);
    }

    @Override
    public ScheduleCalendar load(String id) {
        if (!calendars.containsKey(id)) {
            throw new ScheduleNotFoundException("Schedule not found: " + id);
        }
        return calendars.get(id);
    }

    @Override
    public Map<String, ScheduleCalendar> loadAll() {
        return new LinkedHashMap<>(calendars);
    }
}
