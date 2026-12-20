package software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ScheduleClient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class HttpScheduleClient implements ScheduleClient {
    private final HttpRequester requester;

    public HttpScheduleClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public List<TimeSlot> slotsOf(String scheduleId, LocalDate date) {
        return JsonParser.parseString(requester.get("/schedules/" + HttpRequester.encoded(scheduleId) + "/slots?date=" + date)).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::slotOf)
                .toList();
    }

    private TimeSlot slotOf(JsonObject json) {
        return new TimeSlot(LocalTime.parse(json.get("start").getAsString()), LocalTime.parse(json.get("end").getAsString()));
    }
}
