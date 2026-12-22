package software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ClockingClient;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

public class HttpClockingClient implements ClockingClient {
    private static final String ORIGIN = "App de fichar";
    private final HttpRequester requester;

    public HttpClockingClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public void clockIn(String employeeId, ZoneId zone) {
        requester.post("/clockings/in?" + queryOf(employeeId, zone));
    }

    @Override
    public void clockOut(String employeeId, ZoneId zone) {
        requester.post("/clockings/out?" + queryOf(employeeId, zone));
    }

    @Override
    public List<Clocking> historyOf(String employeeId) {
        return JsonParser.parseString(requester.get("/clockings?employee=" + HttpRequester.encoded(employeeId))).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::clockingOf)
                .toList();
    }

    private String queryOf(String employeeId, ZoneId zone) {
        return "employee=" + HttpRequester.encoded(employeeId) + "&zone=" + HttpRequester.encoded(zone.getId()) + "&origin=" + HttpRequester.encoded(ORIGIN);
    }

    private Clocking clockingOf(JsonObject json) {
        return new Clocking(ClockingType.valueOf(json.get("type").getAsString()), ZonedDateTime.parse(json.get("moment").getAsString()), json.get("origin").getAsString());
    }
}
