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
        return start != null && rotation != null && !rotation.isEmpty() && rotation.stream().allMatch(day -> day != null && day.isComplete());
    }

    private int positionOn(LocalDate date) {
        return Math.floorMod(ChronoUnit.DAYS.between(start, date), rotation.size());
    }
}
