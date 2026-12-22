package software.ulpgc.controlpresencia.scheduleapp;

import software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters.HttpAssignmentClient;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters.HttpScheduleClient;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui.AssignmentsSection;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui.EmployeesSection;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui.SchedulesSection;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui.TeamsSection;
import software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui.WelcomePanel;
import software.ulpgc.controlpresencia.uikit.AppWindow;
import software.ulpgc.controlpresencia.uikit.Icons;
import software.ulpgc.controlpresencia.uikit.Theme;

public class Main {
    private static final HttpEmployeeClient employees = new HttpEmployeeClient(addressOf("EMPLOYEE_URL", "http://localhost:8080"));
    private static final HttpScheduleClient schedules = new HttpScheduleClient(addressOf("SCHEDULE_URL", "http://localhost:8081"));
    private static final HttpAssignmentClient assignments = new HttpAssignmentClient(addressOf("ASSIGNMENT_URL", "http://localhost:8082"));

    static void main(String[] args) {
        Theme.setup();
        AppWindow window = new AppWindow("Control de presencia");
        window.welcome(new WelcomePanel(() -> window.enter("Recursos humanos")));
        window.addSection("Empleados", Icons.person(), new EmployeesSection(employees));
        window.addSection("Equipos", Icons.people(), new TeamsSection(employees));
        window.addSection("Horarios", Icons.clock(), new SchedulesSection(schedules));
        window.addSection("Asignaciones", Icons.pen(), new AssignmentsSection(employees, schedules, assignments));
        window.setVisible(true);
    }

    private static String addressOf(String variable, String byDefault) {
        return System.getenv().getOrDefault(variable, byDefault);
    }
}
