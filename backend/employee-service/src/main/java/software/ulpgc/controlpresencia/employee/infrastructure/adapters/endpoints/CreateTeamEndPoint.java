package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.usecases.CreateTeamUseCase;

public class CreateTeamEndPoint implements Handler {
    private final CreateTeamUseCase useCase;

    public CreateTeamEndPoint(CreateTeamUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(Parameters.required(context, "name")));
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }
}
