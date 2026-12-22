package software.ulpgc.controlpresencia.schedule.architecture.domain;

import java.time.LocalDate;
import java.util.Set;

public record HolidaysRule(Set<LocalDate> holidays) implements WorkingDayRule {
    @Override
    public boolean allows(LocalDate date) {
        return !holidays.contains(date);
    }

    @Override
    public boolean isComplete() {
        return holidays != null;
    }
}
