package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler assignSchedule;
    private final Handler viewAllScheduleAssignments;
    private final Handler unassignSchedule;
    private final Handler viewAssignedSchedule;

    public Webservice(String host, int port, Handler assignSchedule, Handler viewAllScheduleAssignments, Handler unassignSchedule, Handler viewAssignedSchedule) {
        this.host = host;
        this.port = port;
        this.assignSchedule = assignSchedule;
        this.viewAllScheduleAssignments = viewAllScheduleAssignments;
        this.unassignSchedule = unassignSchedule;
        this.viewAssignedSchedule = viewAssignedSchedule;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/schedule-assignments", assignSchedule);
        config.routes.get("/schedule-assignments", viewAllScheduleAssignments);
        config.routes.delete("/schedule-assignments/{id}", unassignSchedule);
        config.routes.get("/schedule-assignments/current", viewAssignedSchedule);
    }
}
