package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewTeamUseCase;

public class ViewTeamEndPoint implements Handler {
    private final ViewTeamUseCase useCase;
    private final Gson gson = new Gson();

    public ViewTeamEndPoint(ViewTeamUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(idOf(context))));
        } catch (TeamNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
