package software.ulpgc.controlpresencia.schedule.architecture.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

public record DaysOfWeekRule(Set<DayOfWeek> days) implements WorkingDayRule {
    @Override
    public boolean allows(LocalDate date) {
        return days.contains(date.getDayOfWeek());
    }

    @Override
    public boolean isComplete() {
        return days != null;
    }
}
