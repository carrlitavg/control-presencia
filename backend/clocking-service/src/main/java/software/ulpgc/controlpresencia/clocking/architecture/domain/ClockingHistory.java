package software.ulpgc.controlpresencia.clocking.architecture.domain;

import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.model.ClockingType;

import java.util.Comparator;
import java.util.List;

public record ClockingHistory(List<Clocking> clockings) {
    public static ClockingHistory of(List<Clocking> clockings) {
        return new ClockingHistory(clockings.stream()
                .sorted(Comparator.comparing(Clocking::moment))
                .toList());
    }

    public boolean isClockedIn() {
        return !clockings.isEmpty() && last().type() == ClockingType.In;
    }

    private Clocking last() {
        return clockings.getLast();
    }
}
