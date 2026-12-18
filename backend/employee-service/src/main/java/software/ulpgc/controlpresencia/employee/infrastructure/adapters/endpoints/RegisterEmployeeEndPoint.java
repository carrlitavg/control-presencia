package software.ulpgc.controlpresencia.employee.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.employee.architecture.usecases.RegisterEmployeeUseCase;

public class RegisterEmployeeEndPoint implements Handler {
    private final RegisterEmployeeUseCase useCase;

    public RegisterEmployeeEndPoint(RegisterEmployeeUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        if (nameOf(context) == null || nameOf(context).isBlank()) {
            context.status(400);
            context.result("Name is required");
            return;
        }
        context.result(useCase.execute(nameOf(context)));
    }

    private String nameOf(Context context) {
        return context.queryParam("name");
    }
}
