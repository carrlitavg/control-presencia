package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.compliance.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.timechange.architecture.model.PlannedPeriod;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

public class HttpScheduleClient implements ScheduleClient {
    private final HttpReader reader;

    public HttpScheduleClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public List<PlannedPeriod> plannedPeriodsOf(String scheduleId, LocalDate date, ZoneId zone) {
        return JsonParser.parseString(reader.get("/schedules/" + HttpReader.encoded(scheduleId) + "/slots?date=" + date).body())
                .getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(slot -> plannedPeriodOf(slot, date, zone))
                .toList();
    }

    private PlannedPeriod plannedPeriodOf(JsonObject slot, LocalDate date, ZoneId zone) {
        return new PlannedPeriod(date, LocalTime.parse(slot.get("start").getAsString()), LocalTime.parse(slot.get("end").getAsString()), zone);
    }
}
