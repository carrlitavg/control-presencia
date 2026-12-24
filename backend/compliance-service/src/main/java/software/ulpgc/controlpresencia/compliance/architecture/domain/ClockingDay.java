package software.ulpgc.controlpresencia.compliance.architecture.domain;

import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;
import software.ulpgc.controlpresencia.timechange.architecture.model.WorkPeriod;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.IntStream;

public record ClockingDay(List<Clocking> clockings) {
    public static ClockingDay of(LocalDate date, List<Clocking> history) {
        return new ClockingDay(IntStream.range(0, history.size())
                .filter(i -> history.get(i).startsOn(date) || closesOn(date, history, i))
                .mapToObj(history::get)
                .toList());
    }

    public ClockingDay during(PlannedPeriod planned) {
        return new ClockingDay(IntStream.range(0, clockings.size())
                .filter(i -> overlaps(planned.toWorkPeriod(), i / 2 * 2))
                .mapToObj(clockings::get)
                .toList());
    }

    public boolean isEmpty() {
        return clockings.isEmpty();
    }

    public boolean isClockedIn() {
        return !isEmpty() && clockings.getLast().isIn();
    }

    public ZonedDateTime firstIn() {
        return clockings.getFirst().moment();
    }

    public ZonedDateTime lastOut() {
        return clockings.getLast().moment();
    }

    public List<WorkPeriod> workPeriods() {
        return IntStream.range(0, clockings.size() / 2)
                .mapToObj(i -> WorkPeriod.between(clockings.get(2 * i).moment(), clockings.get(2 * i + 1).moment()))
                .toList();
    }

    private boolean overlaps(WorkPeriod period, int in) {
        return clockings.get(in).moment().isBefore(period.end()) && isStillInAfter(period.start(), in + 1);
    }

    private boolean isStillInAfter(ZonedDateTime moment, int out) {
        return out == clockings.size() || clockings.get(out).moment().isAfter(moment);
    }

    private static boolean closesOn(LocalDate date, List<Clocking> history, int i) {
        return i > 0 && !history.get(i).isIn() && history.get(i - 1).startsOn(date);
    }
}
