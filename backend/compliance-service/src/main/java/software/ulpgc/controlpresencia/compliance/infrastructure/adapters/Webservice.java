package software.ulpgc.controlpresencia.compliance.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler viewDailyReport;
    private final Handler viewPeriodReport;
    private final Handler viewAllDailyReports;
    private final Handler viewAllPeriodReports;

    public Webservice(String host, int port, Handler viewDailyReport, Handler viewPeriodReport, Handler viewAllDailyReports, Handler viewAllPeriodReports) {
        this.host = host;
        this.port = port;
        this.viewDailyReport = viewDailyReport;
        this.viewPeriodReport = viewPeriodReport;
        this.viewAllDailyReports = viewAllDailyReports;
        this.viewAllPeriodReports = viewAllPeriodReports;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.get("/reports/daily", viewDailyReport);
        config.routes.get("/reports/period", viewPeriodReport);
        config.routes.get("/reports/daily/all", viewAllDailyReports);
        config.routes.get("/reports/period/all", viewAllPeriodReports);
    }
}
