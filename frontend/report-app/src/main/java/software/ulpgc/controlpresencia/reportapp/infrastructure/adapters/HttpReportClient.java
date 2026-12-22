package software.ulpgc.controlpresencia.reportapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Incident;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.ReportClient;

import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class HttpReportClient implements ReportClient {
    private final HttpRequester requester;

    public HttpReportClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public List<DailyReport> dailyReports(LocalDate date, ZoneId zone) {
        return reportsFrom("/reports/daily/all?date=" + date + "&zone=" + HttpRequester.encoded(zone.getId()));
    }

    @Override
    public List<DailyReport> reportsOf(String employeeId, LocalDate from, LocalDate to, ZoneId zone) {
        return reportsFrom("/reports/period?employee=" + HttpRequester.encoded(employeeId) + "&" + queryOf(from, to, zone));
    }

    @Override
    public List<DailyReport> reportsOfEveryone(LocalDate from, LocalDate to, ZoneId zone) {
        return reportsFrom("/reports/period/all?" + queryOf(from, to, zone));
    }

    private String queryOf(LocalDate from, LocalDate to, ZoneId zone) {
        return "from=" + from + "&to=" + to + "&zone=" + HttpRequester.encoded(zone.getId());
    }

    private List<DailyReport> reportsFrom(String path) {
        return JsonParser.parseString(requester.get(path)).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::reportOf)
                .toList();
    }

    private DailyReport reportOf(JsonObject json) {
        return new DailyReport(json.get("employeeId").getAsString(), LocalDate.parse(json.get("date").getAsString()),
                json.get("clockedIn").getAsBoolean(), incidentsOf(json), durationOf(json, "worked"), durationOf(json, "balance"), durationOf(json, "timeChange"));
    }

    private List<Incident> incidentsOf(JsonObject json) {
        return json.getAsJsonArray("incidents").asList().stream()
                .map(incident -> Incident.valueOf(incident.getAsString()))
                .toList();
    }

    private Duration durationOf(JsonObject json, String name) {
        return Duration.parse(json.get(name).getAsString());
    }
}
