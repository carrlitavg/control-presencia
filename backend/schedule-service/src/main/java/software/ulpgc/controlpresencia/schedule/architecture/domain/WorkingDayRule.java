package software.ulpgc.controlpresencia.schedule.architecture.domain;

import java.time.LocalDate;

public interface WorkingDayRule {
    boolean allows(LocalDate date);

    boolean isComplete();
}
