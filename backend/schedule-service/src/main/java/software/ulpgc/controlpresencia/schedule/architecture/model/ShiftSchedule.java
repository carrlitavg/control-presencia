package software.ulpgc.controlpresencia.schedule.architecture.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public record ShiftSchedule(LocalDate start, List<Schedule> rotation) implements Schedule {
    @Override
    public List<TimeSlot> slotsOn(LocalDate date) {
        return rotation.get(positionOn(date)).slotsOn(date);
    }

    private int positionOn(LocalDate date) {
        return Math.floorMod(ChronoUnit.DAYS.between(start, date), rotation.size());
    }
}
