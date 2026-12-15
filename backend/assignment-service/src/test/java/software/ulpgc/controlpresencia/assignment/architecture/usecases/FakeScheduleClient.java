package software.ulpgc.controlpresencia.assignment.architecture.usecases;

import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleClient;

import java.util.Set;

public class FakeScheduleClient implements ScheduleClient {
    private final Set<String> schedules;

    public FakeScheduleClient(Set<String> schedules) {
        this.schedules = schedules;
    }

    @Override
    public boolean exists(String scheduleId) {
        return schedules.contains(scheduleId);
    }
}
