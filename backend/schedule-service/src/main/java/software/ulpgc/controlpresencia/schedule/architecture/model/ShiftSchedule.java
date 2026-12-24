package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public record ShiftSchedule(LocalDate start, List<Schedule> rotation) implements Schedule {
    @Override
    public List<TimeSlot> slotsOn(LocalDate date) {
        return rotation.get(positionOn(date)).slotsOn(date);
    }

    @Override
    public boolean isComplete() {
        return start != null && hasDays() && rotation.stream().allMatch(this::isDayComplete);
    }

    private boolean hasDays() {
        return rotation != null && !rotation.isEmpty();
    }

    private boolean isDayComplete(Schedule day) {
        return day != null && day.isComplete();
    }

    private int positionOn(LocalDate date) {
        return Math.floorMod(ChronoUnit.DAYS.between(start, date), rotation.size());
    }
}
