package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Incident;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class ReportText {
    public static String nameOf(String employeeId, List<Employee> employees) {
        return employees.stream()
                .filter(employee -> employee.id().equals(employeeId))
                .map(Employee::name)
                .findFirst()
                .orElse(employeeId);
    }

    public static String presenceOf(DailyReport report) {
        if (report.clockedIn()) {
            return "Presente";
        }
        return "Fuera";
    }

    public static String incidentsOf(DailyReport report) {
        if (report.incidents().isEmpty()) {
            return "Sin incidencias";
        }
        return report.incidents().stream().map(Incident::toString).collect(Collectors.joining(", "));
    }

    public static String balanceOf(Duration balance) {
        if (balance.isZero()) {
            return "Al día";
        }
        if (balance.isNegative()) {
            return "Le faltan " + durationOf(balance.abs());
        }
        return "Horas extra: " + durationOf(balance);
    }

    public static String durationOf(Duration duration) {
        if (duration.isNegative()) {
            return "-" + durationOf(duration.abs());
        }
        return duration.toHours() + " h " + duration.toMinutesPart() + " min";
    }
}
