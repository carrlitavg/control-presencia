package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class HttpScheduleClient implements ScheduleClient {
    private final HttpRequester requester;

    public HttpScheduleClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public List<Schedule> all() {
        return JsonParser.parseString(requester.get("/schedules")).getAsJsonObject().entrySet().stream()
                .map(this::scheduleOf)
                .sorted(Comparator.comparing(Schedule::name))
                .toList();
    }

    @Override
    public void define(ScheduleDraft draft) {
        requester.post("/schedules", ScheduleJson.of(draft).toString());
    }

    @Override
    public List<TimeSlot> slotsOf(String scheduleId, LocalDate date) {
        return JsonParser.parseString(requester.get("/schedules/" + HttpRequester.encoded(scheduleId) + "/slots?date=" + date)).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(json -> new TimeSlot(LocalTime.parse(json.get("start").getAsString()), LocalTime.parse(json.get("end").getAsString())))
                .toList();
    }

    @Override
    public void addHoliday(String scheduleId, LocalDate date) {
        requester.post("/schedules/" + HttpRequester.encoded(scheduleId) + "/holidays?date=" + date);
    }

    private Schedule scheduleOf(Map.Entry<String, JsonElement> entry) {
        return new Schedule(entry.getKey(), entry.getValue().getAsJsonObject().get("name").getAsString());
    }
}
