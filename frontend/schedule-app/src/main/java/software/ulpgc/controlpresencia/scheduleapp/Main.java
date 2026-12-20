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
import software.ulpgc.controlpresencia.uikit.Theme;

public class Main {
    private static final HttpEmployeeClient employees = new HttpEmployeeClient("http://localhost:8080");
    private static final HttpScheduleClient schedules = new HttpScheduleClient("http://localhost:8081");
    private static final HttpAssignmentClient assignments = new HttpAssignmentClient("http://localhost:8082");

    static void main(String[] args) {
        Theme.setup();
        AppWindow window = new AppWindow("Control de presencia");
        window.welcome(new WelcomePanel(() -> window.enter("Recursos humanos")));
        window.addSection("Empleados", new EmployeesSection(employees));
        window.addSection("Equipos", new TeamsSection(employees));
        window.addSection("Horarios", new SchedulesSection(schedules));
        window.addSection("Asignaciones", new AssignmentsSection(employees, schedules, assignments));
        window.setVisible(true);
    }
}
