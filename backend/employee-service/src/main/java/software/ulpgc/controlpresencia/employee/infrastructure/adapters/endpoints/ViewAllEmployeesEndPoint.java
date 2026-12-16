package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.usecases.ViewAllEmployeesUseCase;

public class ViewAllEmployeesEndPoint implements Handler {
    private final ViewAllEmployeesUseCase useCase;
    private final Gson gson = new Gson();

    public ViewAllEmployeesEndPoint(ViewAllEmployeesUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.contentType("application/json").result(gson.toJson(useCase.execute()));
    }
}
