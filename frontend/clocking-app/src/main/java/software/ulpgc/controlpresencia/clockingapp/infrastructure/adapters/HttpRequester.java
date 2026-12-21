package software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters;

import software.ulpgc.controlpresencia.clockingapp.architecture.domain.RequestFailedException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class HttpRequester {
    private static final Map<Integer, String> MESSAGES = Map.of(
            400, "Faltan datos o hay alguno mal escrito",
            404, "No te encuentro en el sistema",
            409, "Ese fichaje no toca ahora: mira tu último fichaje",
            503, "Un servicio del sistema no responde, prueba en un momento"
    );
    private final String address;
    private final HttpClient client = HttpClient.newHttpClient();

    public HttpRequester(String address) {
        this.address = address;
    }

    public String get(String path) {
        return bodyOf(response(path));
    }

    public HttpResponse<String> response(String path) {
        return send(builderOf(path).GET().build());
    }

    public String post(String path, String body) {
        return bodyOf(send(builderOf(path).POST(HttpRequest.BodyPublishers.ofString(body)).build()));
    }

    public String delete(String path) {
        return bodyOf(send(builderOf(path).DELETE().build()));
    }

    public static String encoded(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RequestFailedException("No se puede conectar con el servidor");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private String bodyOf(HttpResponse<String> response) {
        if (response.statusCode() >= 400) {
            throw new RequestFailedException(MESSAGES.getOrDefault(response.statusCode(), "Algo ha fallado en el servidor"));
        }
        return response.body();
    }

    private HttpRequest.Builder builderOf(String path) {
        return HttpRequest.newBuilder(URI.create(address + path));
    }
}
