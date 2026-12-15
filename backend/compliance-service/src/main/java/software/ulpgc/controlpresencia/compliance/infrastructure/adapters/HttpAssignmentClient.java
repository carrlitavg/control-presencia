package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.compliance.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.compliance.architecture.ports.AssignmentClient;

import java.net.http.HttpResponse;
import java.time.LocalDate;

public class HttpAssignmentClient implements AssignmentClient {
    private final HttpReader reader;

    public HttpAssignmentClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public String scheduleIdOf(String employeeId, LocalDate date) {
        HttpResponse<String> response = reader.get("/schedule-assignments/current?assignee=" + HttpReader.encoded(employeeId) + "&date=" + date);
        if (response.statusCode() == 404) {
            throw new ScheduleNotAssignedException(response.body());
        }
        return JsonParser.parseString(response.body()).getAsJsonObject().get("scheduleId").getAsString();
    }
}
