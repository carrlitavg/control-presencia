package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.assignment.architecture.domain.DateOutOfPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewAssignedScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.ScheduleAssignmentGson;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ViewAssignedScheduleEndPoint implements Handler {
    private final ViewAssignedScheduleUseCase useCase;
    private final Gson gson = ScheduleAssignmentGson.create();

    public ViewAssignedScheduleEndPoint(ViewAssignedScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(required(context, "assignee"), dateOf(context))));
        } catch (ScheduleNotAssignedException | DateOutOfPeriodException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (ServiceUnavailableException e) {
            context.status(503);
            context.result(e.getMessage());
        } catch (IllegalArgumentException | DateTimeParseException e) {
            context.status(400);
            context.result(e.getMessage());
        }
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
