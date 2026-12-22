package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import software.ulpgc.controlpresencia.compliance.architecture.domain.ServiceUnavailableException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpReader {
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpReader(String address) {
        this.address = address;
    }

    public HttpResponse<String> get(String path) {
        HttpResponse<String> response = send(path);
        if (response.statusCode() >= 500) {
            throw new ServiceUnavailableException(address + " is not available");
        }
        return response;
    }

    public static String encoded(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private HttpResponse<String> send(String path) {
        try {
            return client.send(requestOf(path), HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new ServiceUnavailableException(address + " is not available");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpRequest requestOf(String path) {
        return HttpRequest.newBuilder(URI.create(address + path)).GET().build();
    }
}
