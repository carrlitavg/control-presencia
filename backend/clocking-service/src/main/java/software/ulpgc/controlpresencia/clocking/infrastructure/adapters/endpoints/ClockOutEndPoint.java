package software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.clocking.architecture.domain.NotClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockOutUseCase;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class ClockOutEndPoint implements Handler {
    private final ClockOutUseCase useCase;

    public ClockOutEndPoint(ClockOutUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(Parameters.required(context, "employee"), now(context), Parameters.required(context, "origin")));
        } catch (NotClockedInException e) {
            context.status(409);
            context.result(e.getMessage());
        } catch (IllegalArgumentException | DateTimeException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private ZonedDateTime now(Context context) {
        return ZonedDateTime.now(ZoneId.of(Parameters.required(context, "zone"))).truncatedTo(ChronoUnit.SECONDS);
    }
}
