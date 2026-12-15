package software.ulpgc.controlpresencia.schedule.architecture.domain;

import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public class ScheduleCalendar {
    private final String name;
    private final Schedule schedule;
    private final List<WorkingDayRule> rules;

    public ScheduleCalendar(String name, Schedule schedule, List<WorkingDayRule> rules) {
        this.name = name;
        this.schedule = schedule;
        this.rules = rules;
    }

    public String name() {
        return name;
    }

    public List<TimeSlot> slotsOn(LocalDate date) {
        if (!isWorkingDay(date)) {
            return List.of();
        }
        return schedule.slotsOn(date);
    }

    public ScheduleCalendar add(WorkingDayRule rule) {
        return new ScheduleCalendar(name, schedule, rulesWith(rule));
    }

    private List<WorkingDayRule> rulesWith(WorkingDayRule rule) {
        return Stream.concat(rules.stream(), Stream.of(rule)).toList();
    }

    private boolean isWorkingDay(LocalDate date) {
        return rules.stream().allMatch(rule -> rule.allows(date));
    }
}
