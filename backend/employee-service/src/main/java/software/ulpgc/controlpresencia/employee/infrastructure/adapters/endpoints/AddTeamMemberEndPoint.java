package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.usecases.AddTeamMemberUseCase;

public class AddTeamMemberEndPoint implements Handler {
    private final AddTeamMemberUseCase useCase;
    private final Gson gson = new Gson();

    public AddTeamMemberEndPoint(AddTeamMemberUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(idOf(context), required(context, "employee"))));
        } catch (TeamNotFoundException | EmployeeNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private String required(Context context, String name) {
        if (context.queryParam(name) == null || context.queryParam(name).isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return context.queryParam(name);
    }
}
