package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.AssignmentClient;

import java.time.LocalDate;
import java.util.List;

public class HttpAssignmentClient implements AssignmentClient {
    private final HttpRequester requester;

    public HttpAssignmentClient(String address) {
        this.requester = new HttpRequester(address);
    }

    @Override
    public void assign(String scheduleId, String assigneeId, AssigneeType type, LocalDate since, LocalDate until) {
        requester.post("/schedule-assignments?schedule=" + HttpRequester.encoded(scheduleId) + "&assignee=" + HttpRequester.encoded(assigneeId)
                + "&type=" + type.name() + "&since=" + since + "&until=" + until, "");
    }

    @Override
    public List<ScheduleAssignment> assignmentsOf(String assigneeId) {
        return JsonParser.parseString(requester.get("/schedule-assignments?assignee=" + HttpRequester.encoded(assigneeId))).getAsJsonArray().asList().stream()
                .map(JsonElement::getAsJsonObject)
                .map(this::assignmentOf)
                .toList();
    }

    @Override
    public void unassign(String assignmentId) {
        requester.delete("/schedule-assignments/" + HttpRequester.encoded(assignmentId));
    }

    private ScheduleAssignment assignmentOf(JsonObject json) {
        return new ScheduleAssignment(json.get("id").getAsString(), json.get("scheduleId").getAsString(), json.get("assigneeId").getAsString(),
                LocalDate.parse(json.get("since").getAsString()), LocalDate.parse(json.get("until").getAsString()));
    }
}
