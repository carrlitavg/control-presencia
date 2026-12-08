package software.ulpgc.controlpresencia.assignment;

import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.AssignScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.UnassignScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewAssignedScheduleUseCase;
import software.ulpgc.controlpresencia.assignment.architecture.usecases.ViewScheduleAssignmentsUseCase;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.FileScheduleAssignmentStore;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.AssignScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.UnassignScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.ViewAssignedScheduleEndPoint;
import software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints.ViewScheduleAssignmentsEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new AssignScheduleEndPoint(new AssignScheduleUseCase(store())),
                new ViewScheduleAssignmentsEndPoint(new ViewScheduleAssignmentsUseCase(store())),
                new UnassignScheduleEndPoint(new UnassignScheduleUseCase(store())),
                new ViewAssignedScheduleEndPoint(new ViewAssignedScheduleUseCase(store()))
        ).start();
    }

    private static ScheduleAssignmentStore store() {
        return new FileScheduleAssignmentStore(Path.of("schedule-assignments"));
    }
}
