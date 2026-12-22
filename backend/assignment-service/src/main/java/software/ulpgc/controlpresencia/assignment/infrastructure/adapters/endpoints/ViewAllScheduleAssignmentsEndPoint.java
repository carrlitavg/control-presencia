package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewAllScheduleAssignmentsUseCase;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.ScheduleAssignmentGson;

public class ViewAllScheduleAssignmentsEndPoint implements Handler {
    private final ViewAllScheduleAssignmentsUseCase useCase;
    private final Gson gson = ScheduleAssignmentGson.create();

    public ViewAllScheduleAssignmentsEndPoint(ViewAllScheduleAssignmentsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.contentType("application/json").result(gson.toJson(useCase.execute()));
    }
}
