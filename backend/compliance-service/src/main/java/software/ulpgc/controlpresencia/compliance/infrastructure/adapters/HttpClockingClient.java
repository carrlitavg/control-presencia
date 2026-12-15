package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ClockingClient;

import java.time.ZonedDateTime;
import java.util.List;

public class HttpClockingClient implements ClockingClient {
    private final HttpReader reader;

    public HttpClockingClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public List<Clocking> historyOf(String employeeId) {
        return JsonParser.parseString(reader.get("/clockings?employee=" + HttpReader.encoded(employeeId)).body())
                .getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::clockingOf)
                .toList();
    }

    private Clocking clockingOf(JsonObject json) {
        return new Clocking(ClockingType.valueOf(json.get("type").getAsString()), ZonedDateTime.parse(json.get("moment").getAsString()));
    }
}
