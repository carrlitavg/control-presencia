package software.ulpgc.controlpresencia.clocking.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.clocking.architecture.domain.AlreadyClockedInException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.clocking.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.clocking.architecture.usecases.ClockInUseCase;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class ClockInEndPoint implements Handler {
    private final ClockInUseCase useCase;

    public ClockInEndPoint(ClockInUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(Parameters.required(context, "employee"), now(context), Parameters.required(context, "origin")));
        } catch (EmployeeNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (AlreadyClockedInException e) {
            context.status(409);
            context.result(e.getMessage());
        } catch (ServiceUnavailableException e) {
            context.status(503);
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
