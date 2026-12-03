package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler registerEmployee;
    private final Handler viewEmployee;
    private final Handler createTeam;
    private final Handler addTeamMember;
    private final Handler viewTeam;

    public Webservice(String host, int port, Handler registerEmployee, Handler viewEmployee, Handler createTeam, Handler addTeamMember, Handler viewTeam) {
        this.host = host;
        this.port = port;
        this.registerEmployee = registerEmployee;
        this.viewEmployee = viewEmployee;
        this.createTeam = createTeam;
        this.addTeamMember = addTeamMember;
        this.viewTeam = viewTeam;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/employees", registerEmployee);
        config.routes.get("/employees/{id}", viewEmployee);
        config.routes.post("/teams", createTeam);
        config.routes.post("/teams/{id}/members", addTeamMember);
        config.routes.get("/teams/{id}", viewTeam);
    }
}
