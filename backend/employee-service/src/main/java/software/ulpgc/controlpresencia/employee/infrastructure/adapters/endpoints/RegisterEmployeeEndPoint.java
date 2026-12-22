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
        try {
            context.result(useCase.execute(Parameters.required(context, "name")));
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }
}
