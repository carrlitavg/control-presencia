package software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.EmployeeClient;

import java.util.List;

public class HttpEmployeeClient implements EmployeeClient {
    private final HttpRequester requester;

    public HttpEmployeeClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public List<Employee> all() {
        return JsonParser.parseString(requester.get("/employees")).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::employeeOf)
                .toList();
    }

    @Override
    public List<String> teamsOf(String employeeId) {
        return JsonParser.parseString(requester.get("/employees/" + HttpRequester.encoded(employeeId) + "/teams")).getAsJsonArray().asList().stream()
                .map(team -> team.getAsJsonObject().get("name").getAsString())
                .toList();
    }

    private Employee employeeOf(JsonObject json) {
        return new Employee(json.get("id").getAsString(), json.get("name").getAsString());
    }
}
