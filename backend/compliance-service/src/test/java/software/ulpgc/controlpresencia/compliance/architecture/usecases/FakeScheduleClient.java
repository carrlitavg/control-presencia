package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import software.ulpgc.controlpresencia.compliance.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

public class FakeScheduleClient implements ScheduleClient {
    private final LocalTime start;
    private final LocalTime end;

    public FakeScheduleClient(String start, String end) {
        this.start = LocalTime.parse(start);
        this.end = LocalTime.parse(end);
    }

    @Override
    public List<PlannedPeriod> plannedPeriodsOf(String scheduleId, LocalDate date, ZoneId zone) {
        return List.of(new PlannedPeriod(date, start, end, zone));
    }
}
