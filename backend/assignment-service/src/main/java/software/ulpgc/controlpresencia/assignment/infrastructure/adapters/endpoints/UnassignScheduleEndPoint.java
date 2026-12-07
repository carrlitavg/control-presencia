package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.UnassignScheduleUseCase;

public class UnassignScheduleEndPoint implements Handler {
    private final UnassignScheduleUseCase useCase;

    public UnassignScheduleEndPoint(UnassignScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            useCase.execute(idOf(context));
        } catch (ScheduleAssignmentNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
