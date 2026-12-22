package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;

import java.net.http.HttpResponse;
import java.util.List;

public class HttpEmployeeClient implements EmployeeClient {
    private final HttpReader reader;

    public HttpEmployeeClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public boolean exists(String employeeId) {
        return reader.get("/employees/" + HttpReader.encoded(employeeId)).statusCode() == 200;
    }

    @Override
    public boolean teamExists(String teamId) {
        return reader.get("/teams/" + HttpReader.encoded(teamId)).statusCode() == 200;
    }

    @Override
    public List<String> teamsOf(String employeeId) {
        return teamIdsIn(reader.get("/employees/" + HttpReader.encoded(employeeId) + "/teams"));
    }

    private List<String> teamIdsIn(HttpResponse<String> response) {
        if (response.statusCode() != 200) {
            return List.of();
        }
        return JsonParser.parseString(response.body()).getAsJsonArray().asList().stream()
                .map(team -> team.getAsJsonObject().get("id").getAsString())
                .toList();
    }
}
