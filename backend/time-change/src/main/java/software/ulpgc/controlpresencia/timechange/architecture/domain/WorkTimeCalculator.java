package software.ulpgc.controlpresencia.timechange.architecture.domain;

import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;
import software.ulpgc.controlpresencia.timechange.architecture.model.WorkPeriod;

import java.time.Duration;
import java.util.List;

public class WorkTimeCalculator {
    public Duration balance(List<PlannedPeriod> planned, List<WorkPeriod> worked) {
        return totalOf(worked).minus(totalOf(realPeriodsOf(planned)));
    }

    public Duration timeChange(List<PlannedPeriod> planned) {
        return totalOf(realPeriodsOf(planned)).minus(clockTotalOf(planned));
    }

    private List<WorkPeriod> realPeriodsOf(List<PlannedPeriod> planned) {
        return planned.stream().map(PlannedPeriod::toWorkPeriod).toList();
    }

    private Duration totalOf(List<WorkPeriod> periods) {
        return periods.stream().map(WorkPeriod::duration).reduce(Duration.ZERO, Duration::plus);
    }

    private Duration clockTotalOf(List<PlannedPeriod> planned) {
        return planned.stream().map(PlannedPeriod::clockDuration).reduce(Duration.ZERO, Duration::plus);
    }
}
