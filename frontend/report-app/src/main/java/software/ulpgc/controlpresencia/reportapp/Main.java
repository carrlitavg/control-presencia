package software.ulpgc.controlpresencia.reportapp;

import software.ulpgc.controlpresencia.reportapp.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.reportapp.infrastructure.adapters.HttpReportClient;
import software.ulpgc.controlpresencia.reportapp.infrastructure.ui.ReportsSection;
import software.ulpgc.controlpresencia.reportapp.infrastructure.ui.TodaySection;
import software.ulpgc.controlpresencia.reportapp.infrastructure.ui.WelcomePanel;
import software.ulpgc.controlpresencia.uikit.AppWindow;
import software.ulpgc.controlpresencia.uikit.Icons;
import software.ulpgc.controlpresencia.uikit.Theme;

import java.time.ZoneId;

public class Main {
    private static final HttpEmployeeClient employees = new HttpEmployeeClient(addressOf("EMPLOYEE_URL", "http://localhost:8080"));
    private static final HttpReportClient reports = new HttpReportClient(addressOf("COMPLIANCE_URL", "http://localhost:8084"));

    static void main(String[] args) {
        Theme.setup();
        AppWindow window = new AppWindow("Control de presencia");
        window.welcome(new WelcomePanel(() -> window.enter("Encargado")));
        window.addSection("Hoy", Icons.today(), new TodaySection(employees, reports, ZoneId.systemDefault()));
        window.addSection("Incidencias", Icons.alert(), new ReportsSection(employees, reports, ZoneId.systemDefault()));
        window.setVisible(true);
    }

    private static String addressOf(String variable, String byDefault) {
        return System.getenv().getOrDefault(variable, byDefault);
    }
}
