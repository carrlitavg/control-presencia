package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler viewDailyReport;
    private final Handler viewPeriodReport;

    public Webservice(String host, int port, Handler viewDailyReport, Handler viewPeriodReport) {
        this.host = host;
        this.port = port;
        this.viewDailyReport = viewDailyReport;
        this.viewPeriodReport = viewPeriodReport;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.get("/reports/daily", viewDailyReport);
        config.routes.get("/reports/period", viewPeriodReport);
    }
}
