package software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.DefineScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.ScheduleGson;

import java.time.format.DateTimeParseException;

public class DefineScheduleEndPoint implements Handler {
    private final DefineScheduleUseCase useCase;
    private final Gson gson = ScheduleGson.create();

    public DefineScheduleEndPoint(DefineScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(calendarOf(context)));
        } catch (JsonParseException | DateTimeParseException | IllegalArgumentException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private ScheduleCalendar calendarOf(Context context) {
        return complete(gson.fromJson(context.body(), ScheduleCalendar.class));
    }

    private ScheduleCalendar complete(ScheduleCalendar calendar) {
        if (calendar == null || !calendar.isComplete()) {
            throw new IllegalArgumentException("The schedule needs a name, its slots and its rules");
        }
        return calendar;
    }
}
