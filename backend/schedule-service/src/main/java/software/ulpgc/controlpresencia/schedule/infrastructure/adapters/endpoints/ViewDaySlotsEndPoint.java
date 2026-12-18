package software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewDaySlotsUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.ScheduleGson;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ViewDaySlotsEndPoint implements Handler {
    private final ViewDaySlotsUseCase useCase;
    private final Gson gson = ScheduleGson.create();

    public ViewDaySlotsEndPoint(ViewDaySlotsUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(idOf(context), dateOf(context))));
        } catch (ScheduleNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (IllegalArgumentException | DateTimeParseException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private String idOf(Context context) {
        return context.pathParam("id");
    }

    private LocalDate dateOf(Context context) {
        return LocalDate.parse(required(context, "date"));
    }

    private String required(Context context, String name) {
        if (context.queryParam(name) == null || context.queryParam(name).isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return context.queryParam(name);
    }
}
