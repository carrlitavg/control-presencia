package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Incident;
import software.ulpgc.controlpresencia.uikit.Theme;

import java.awt.*;

public class StatusColor {
    public static Color of(DailyReport report) {
        if (report.incidents().isEmpty()) {
            return Theme.GREEN;
        }
        if (report.incidents().contains(Incident.Absent) || report.incidents().contains(Incident.PendingClockOut)) {
            return Theme.RED;
        }
        return Theme.ORANGE;
    }
}
