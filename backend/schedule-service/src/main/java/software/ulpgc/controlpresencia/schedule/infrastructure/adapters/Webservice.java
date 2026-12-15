package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler defineSchedule;
    private final Handler viewSchedule;
    private final Handler viewAllSchedules;
    private final Handler viewDaySlots;
    private final Handler addHoliday;

    public Webservice(String host, int port, Handler defineSchedule, Handler viewSchedule, Handler viewAllSchedules, Handler viewDaySlots, Handler addHoliday) {
        this.host = host;
        this.port = port;
        this.defineSchedule = defineSchedule;
        this.viewSchedule = viewSchedule;
        this.viewAllSchedules = viewAllSchedules;
        this.viewDaySlots = viewDaySlots;
        this.addHoliday = addHoliday;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/schedules", defineSchedule);
        config.routes.get("/schedules", viewAllSchedules);
        config.routes.get("/schedules/{id}", viewSchedule);
        config.routes.get("/schedules/{id}/slots", viewDaySlots);
        config.routes.post("/schedules/{id}/holidays", addHoliday);
    }
}
