package software.ulpgc.controlpresencia.compliance.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.compliance.architecture.domain.ScheduleNotAssignedException;
import software.ulpgc.controlpresencia.compliance.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.compliance.architecture.usecases.ViewDailyReportUseCase;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.ComplianceGson;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.ZoneId;

public class ViewDailyReportEndPoint implements Handler {
    private final ViewDailyReportUseCase useCase;
    private final Gson gson = ComplianceGson.create();

    public ViewDailyReportEndPoint(ViewDailyReportUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.contentType("application/json").result(gson.toJson(useCase.execute(required(context, "employee"), dateOf(context), zoneOf(context))));
        } catch (ScheduleNotAssignedException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (ServiceUnavailableException e) {
            context.status(503);
            context.result(e.getMessage());
        } catch (IllegalArgumentException | DateTimeException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private LocalDate dateOf(Context context) {
        return LocalDate.parse(required(context, "date"));
    }

    private ZoneId zoneOf(Context context) {
        return ZoneId.of(required(context, "zone"));
    }

    private String required(Context context, String name) {
        if (context.queryParam(name) == null || context.queryParam(name).isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return context.queryParam(name);
    }
}
