package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Handler;

public class Webservice {
    private final String host;
    private final int port;
    private final Handler registerEmployee;
    private final Handler viewEmployee;
    private final Handler viewAllEmployees;
    private final Handler viewEmployeeTeams;
    private final Handler createTeam;
    private final Handler addTeamMember;
    private final Handler viewTeam;
    private final Handler viewAllTeams;

    public Webservice(String host, int port, Handler registerEmployee, Handler viewEmployee, Handler viewAllEmployees, Handler viewEmployeeTeams,
                      Handler createTeam, Handler addTeamMember, Handler viewTeam, Handler viewAllTeams) {
        this.host = host;
        this.port = port;
        this.registerEmployee = registerEmployee;
        this.viewEmployee = viewEmployee;
        this.viewAllEmployees = viewAllEmployees;
        this.viewEmployeeTeams = viewEmployeeTeams;
        this.createTeam = createTeam;
        this.addTeamMember = addTeamMember;
        this.viewTeam = viewTeam;
        this.viewAllTeams = viewAllTeams;
    }

    public void start() {
        Javalin.create(this::init).start(host, port);
    }

    private void init(JavalinConfig config) {
        config.routes.post("/employees", registerEmployee);
        config.routes.get("/employees", viewAllEmployees);
        config.routes.get("/employees/{id}", viewEmployee);
        config.routes.get("/employees/{id}/teams", viewEmployeeTeams);
        config.routes.post("/teams", createTeam);
        config.routes.get("/teams", viewAllTeams);
        config.routes.post("/teams/{id}/members", addTeamMember);
        config.routes.get("/teams/{id}", viewTeam);
    }
}
