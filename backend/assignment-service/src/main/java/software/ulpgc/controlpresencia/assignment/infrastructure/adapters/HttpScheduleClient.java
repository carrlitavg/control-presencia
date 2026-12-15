package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import software.ulpgc.controlpresencia.assignment.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleClient;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpScheduleClient implements ScheduleClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpScheduleClient(String address) {
        this.address = address;
    }

    @Override
    public boolean exists(String scheduleId) {
        return send(viewRequest(scheduleId)).statusCode() == 200;
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new ServiceUnavailableException(address + " is not available");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpRequest viewRequest(String scheduleId) {
        return HttpRequest.newBuilder(URI.create(address + "/schedules/" + encoded(scheduleId)))
                .GET()
                .build();
    }

    private String encoded(String scheduleId) {
        return URLEncoder.encode(scheduleId, StandardCharsets.UTF_8);
    }
}
