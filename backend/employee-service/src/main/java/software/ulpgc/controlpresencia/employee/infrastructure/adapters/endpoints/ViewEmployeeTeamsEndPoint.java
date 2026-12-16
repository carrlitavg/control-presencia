package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewEmployeeTeamsUseCase;

public class ViewEmployeeTeamsEndPoint implements Handler {
    private final ViewEmployeeTeamsUseCase useCase;
    private final Gson gson = new Gson();

    public ViewEmployeeTeamsEndPoint(ViewEmployeeTeamsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(idOf(context))));
        } catch (EmployeeNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }
}
