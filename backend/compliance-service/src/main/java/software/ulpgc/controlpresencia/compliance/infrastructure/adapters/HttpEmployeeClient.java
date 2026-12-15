package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.compliance.architecture.ports.EmployeeClient;

import java.util.List;

public class HttpEmployeeClient implements EmployeeClient {
    private final HttpReader reader;

    public HttpEmployeeClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public List<String> employeeIds() {
        return JsonParser.parseString(reader.get("/employees").body())
                .getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(json -> json.get("id").getAsString())
                .toList();
    }
}
