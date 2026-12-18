package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewScheduleAssignmentsUseCase;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.ScheduleAssignmentGson;

public class ViewScheduleAssignmentsEndPoint implements Handler {
    private final ViewScheduleAssignmentsUseCase useCase;
    private final Gson gson = ScheduleAssignmentGson.create();

    public ViewScheduleAssignmentsEndPoint(ViewScheduleAssignmentsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        if (assigneeOf(context) == null || assigneeOf(context).isBlank()) {
            context.status(400);
            context.result("Assignee is required");
            return;
        }
        context.contentType("application/json").result(gson.toJson(useCase.execute(assigneeOf(context))));
    }

    private String assigneeOf(Context context) {
        return context.queryParam("assignee");
    }
}
