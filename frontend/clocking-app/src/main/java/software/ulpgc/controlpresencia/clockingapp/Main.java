package software.ulpgc.controlpresencia.clockingapp;

import software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters.HttpAssignmentClient;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters.HttpClockingClient;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.adapters.HttpScheduleClient;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.ClockSection;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.ClockingMessage;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.EmployeeSession;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.HistorySection;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.ProfileSection;
import software.ulpgc.controlpresencia.clockingapp.infrastructure.ui.WelcomePanel;
import software.ulpgc.controlpresencia.uikit.AppWindow;
import software.ulpgc.controlpresencia.uikit.Icons;
import software.ulpgc.controlpresencia.uikit.Theme;

import java.time.ZoneId;

public class Main {
    private static final HttpEmployeeClient employees = new HttpEmployeeClient(addressOf("EMPLOYEE_URL", "http://localhost:8080"));
    private static final HttpClockingClient clockings = new HttpClockingClient(addressOf("CLOCKING_URL", "http://localhost:8083"));
    private static final EmployeeSession session = new EmployeeSession();

    static void main(String[] args) {
        Theme.setup();
        AppWindow window = new AppWindow("Control de presencia");
        window.welcome(new WelcomePanel(employees, employee -> {
            session.enter(employee);
            window.enter(employee.name());
        }));
        window.addSection("Fichar", Icons.clock(), new ClockSection(clockings, message(), session, ZoneId.systemDefault()));
        window.addSection("Mis fichajes", Icons.list(), new HistorySection(clockings, session));
        window.addSection("Mi perfil", Icons.person(), new ProfileSection(employees, clockings, message(), session));
        window.setVisible(true);
    }

    private static ClockingMessage message() {
        return new ClockingMessage(new HttpAssignmentClient(addressOf("ASSIGNMENT_URL", "http://localhost:8082")),
                new HttpScheduleClient(addressOf("SCHEDULE_URL", "http://localhost:8081")), ZoneId.systemDefault());
    }

    private static String addressOf(String variable, String byDefault) {
        return System.getenv().getOrDefault(variable, byDefault);
    }
}
