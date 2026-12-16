package software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewAllSchedulesUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.ScheduleGson;

public class ViewAllSchedulesEndPoint implements Handler {
    private final ViewAllSchedulesUseCase useCase;
    private final Gson gson = ScheduleGson.create();

    public ViewAllSchedulesEndPoint(ViewAllSchedulesUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        context.contentType("application/json").result(gson.toJson(useCase.execute()));
    }
}
