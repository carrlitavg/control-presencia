package software.ulpgc.controlpresencia.schedule.architecture.ports;

import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;

import java.util.Map;

public interface ScheduleStore {
    void save(String id, ScheduleCalendar calendar);
    ScheduleCalendar load(String id);
    Map<String, ScheduleCalendar> loadAll();
}
