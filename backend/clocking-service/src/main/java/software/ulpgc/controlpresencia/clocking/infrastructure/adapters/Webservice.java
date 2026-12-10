package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler clockIn;
    private final Handler clockOut;
    private final Handler viewClockingHistory;

    public Webservice(String host, int port, Handler clockIn, Handler clockOut, Handler viewClockingHistory) {
        this.host = host;
        this.port = port;
        this.clockIn = clockIn;
        this.clockOut = clockOut;
        this.viewClockingHistory = viewClockingHistory;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/clockings/in", clockIn);
        config.routes.post("/clockings/out", clockOut);
        config.routes.get("/clockings", viewClockingHistory);
    }
}
