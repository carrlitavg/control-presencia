package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.assignment.architecture.ports.EmployeeClient;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class HttpEmployeeClient implements EmployeeClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpEmployeeClient(String address) {
        this.address = address;
    }

    @Override
    public boolean exists(String employeeId) {
        return get("/employees/" + encoded(employeeId)).statusCode() == 200;
    }

    @Override
    public boolean teamExists(String teamId) {
        return get("/teams/" + encoded(teamId)).statusCode() == 200;
    }

    @Override
    public List<String> teamsOf(String employeeId) {
        return teamIdsIn(get("/employees/" + encoded(employeeId) + "/teams"));
    }

    private List<String> teamIdsIn(HttpResponse<String> response) {
        if (response.statusCode() != 200) {
            return List.of();
        }
        return JsonParser.parseString(response.body()).getAsJsonArray().asList().stream()
                .map(team -> team.getAsJsonObject().get("id").getAsString())
                .toList();
    }

    private HttpResponse<String> get(String path) {
        try {
            return client.send(HttpRequest.newBuilder(URI.create(address + path)).GET().build(), HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new ServiceUnavailableException(address + " is not available");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private String encoded(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
