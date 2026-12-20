package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Team;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;

import java.util.List;

public class HttpEmployeeClient implements EmployeeClient {
    private final HttpRequester requester;

    public HttpEmployeeClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public List<Employee> all() {
        return objectsOf("/employees").stream()
                .map(json -> new Employee(json.get("id").getAsString(), json.get("name").getAsString()))
                .toList();
    }

    @Override
    public void register(String name) {
        requester.post("/employees?name=" + HttpRequester.encoded(name), "");
    }

    @Override
    public List<Team> teams() {
        return objectsOf("/teams").stream()
                .map(this::teamOf)
                .toList();
    }

    @Override
    public void createTeam(String name) {
        requester.post("/teams?name=" + HttpRequester.encoded(name), "");
    }

    @Override
    public void addMember(String teamId, String employeeId) {
        requester.post("/teams/" + HttpRequester.encoded(teamId) + "/members?employee=" + HttpRequester.encoded(employeeId), "");
    }

    private List<JsonObject> objectsOf(String path) {
        return JsonParser.parseString(requester.get(path)).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .toList();
    }

    private Team teamOf(JsonObject json) {
        return new Team(json.get("id").getAsString(), json.get("name").getAsString(),
                json.getAsJsonArray("members").asList().stream().map(JsonElement::getAsString).toList());
    }
}
