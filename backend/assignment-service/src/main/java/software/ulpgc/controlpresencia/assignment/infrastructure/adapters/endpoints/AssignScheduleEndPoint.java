package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import software.ulpgc.controlpresencia.assignment.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.InvalidPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.OverlappingPeriodException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ServiceUnavailableException;
import software.ulpgc.controlpresencia.assignment.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.AssignScheduleUseCase;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AssignScheduleEndPoint implements Handler {
    private final AssignScheduleUseCase useCase;

    public AssignScheduleEndPoint(AssignScheduleUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Context context) {
        try {
            context.result(useCase.execute(Parameters.required(context, "schedule"), Parameters.required(context, "assignee"), typeOf(context), sinceOf(context), untilOf(context)));
        } catch (ScheduleNotFoundException | EmployeeNotFoundException | TeamNotFoundException e) {
            context.status(404);
            context.result(e.getMessage());
        } catch (OverlappingPeriodException e) {
            context.status(409);
            context.result(e.getMessage());
        } catch (ServiceUnavailableException e) {
            context.status(503);
            context.result(e.getMessage());
        } catch (InvalidPeriodException | IllegalArgumentException | DateTimeParseException e) {
            context.status(400);
            context.result(e.getMessage());
        }
    }

    private AssigneeType typeOf(Context context) {
        return AssigneeType.valueOf(Parameters.required(context, "type"));
    }

    private LocalDate sinceOf(Context context) {
        return LocalDate.parse(Parameters.required(context, "since"));
    }

    private LocalDate untilOf(Context context) {
        return LocalDate.parse(Parameters.required(context, "until"));
    }
}
