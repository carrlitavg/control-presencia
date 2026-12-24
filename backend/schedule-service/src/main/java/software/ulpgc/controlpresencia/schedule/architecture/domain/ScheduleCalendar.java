package software.ulpgc.controlpresencia.schedule.architecture.domain;

import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public record ScheduleCalendar(String name, Schedule schedule, List<WorkingDayRule> rules) {
    public List<TimeSlot> slotsOn(LocalDate date) {
        if (!isWorkingDay(date)) {
            return List.of();
        }
        return schedule.slotsOn(date);
    }

    public ScheduleCalendar add(WorkingDayRule rule) {
        return new ScheduleCalendar(name, schedule, rulesWith(rule));
    }

    public boolean isComplete() {
        return hasName() && hasCompleteSchedule() && hasCompleteRules();
    }

    private List<WorkingDayRule> rulesWith(WorkingDayRule rule) {
        return Stream.concat(rules.stream(), Stream.of(rule)).toList();
    }

    private boolean hasName() {
        return name != null && !name.isBlank();
    }

    private boolean hasCompleteSchedule() {
        return schedule != null && schedule.isComplete();
    }

    private boolean hasCompleteRules() {
        return rules != null && rules.stream().allMatch(rule -> rule != null && rule.isComplete());
    }

    private boolean isWorkingDay(LocalDate date) {
        return rules.stream().allMatch(rule -> rule.allows(date));
    }
}
