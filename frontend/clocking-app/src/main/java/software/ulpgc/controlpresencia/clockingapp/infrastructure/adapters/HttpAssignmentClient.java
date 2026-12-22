package software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.AssignmentClient;

import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.Optional;

public class HttpAssignmentClient implements AssignmentClient {
    private final HttpRequester requester;

    public HttpAssignmentClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public Optional<String> scheduleIdOf(String employeeId, LocalDate date) {
        HttpResponse<String> response = requester.response("/schedule-assignments/current?assignee=" + HttpRequester.encoded(employeeId) + "&date=" + date);
        if (response.statusCode() == 404) {
            return Optional.empty();
        }
        return Optional.of(JsonParser.parseString(HttpRequester.bodyOf(response)).getAsJsonObject().get("scheduleId").getAsString());
    }
}
