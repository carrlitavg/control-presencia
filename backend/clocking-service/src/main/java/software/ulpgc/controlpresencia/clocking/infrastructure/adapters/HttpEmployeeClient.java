package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import software.ulpgc.controlpresencia.clocking.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpEmployeeClient implements EmployeeClient {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpEmployeeClient(String address) {
        this.address = address;
    }

    @Override
    public boolean exists(String employeeId) {
        return send(viewRequest(employeeId)).statusCode() == 200;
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

    private HttpRequest viewRequest(String employeeId) {
        return HttpRequest.newBuilder(URI.create(address + "/employees/" + encoded(employeeId)))
                .GET()
                .build();
    }

    private String encoded(String employeeId) {
        return URLEncoder.encode(employeeId, StandardCharsets.UTF_8);
    }
}
