package software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ViewClockingHistoryUseCase;
import software.ulpgc.controlpresencia.clocking.infrastructure.adapters.ClockingGson;

public class ViewClockingHistoryEndPoint implements Handler {
    private final ViewClockingHistoryUseCase useCase;
    private final Gson gson = ClockingGson.create();

    public ViewClockingHistoryEndPoint(ViewClockingHistoryUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(Parameters.required(context, "employee"))));
        } catch (IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }
}
