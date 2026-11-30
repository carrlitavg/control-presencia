package software.ulpgc.controlpresencia.schedule.architecture.domain;

import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;

public class ScheduleCalendar {
    private final Schedule schedule;
    private final List<WorkingDayRule> rules;

    public ScheduleCalendar(Schedule schedule, List<WorkingDayRule> rules) {
        this.schedule = schedule;
        this.rules = rules;
    }

    public List<TimeSlot> slotsOn(LocalDate date) {
        if (!isWorkingDay(date)) {
            return List.of();
        }
        return schedule.slotsOn(date);
    }

    private boolean isWorkingDay(LocalDate date) {
        return rules.stream().allMatch(rule -> rule.allows(date));
    }
}
