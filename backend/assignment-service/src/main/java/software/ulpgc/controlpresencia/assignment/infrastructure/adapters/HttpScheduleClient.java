package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleClient;

public class HttpScheduleClient implements ScheduleClient {
    private final HttpReader reader;

    public HttpScheduleClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public boolean exists(String scheduleId) {
        return reader.get("/schedules/" + HttpReader.encoded(scheduleId)).statusCode() == 200;
    }
}
