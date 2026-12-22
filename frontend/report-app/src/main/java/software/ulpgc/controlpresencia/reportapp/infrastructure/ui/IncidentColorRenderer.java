package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class IncidentColorRenderer extends DefaultTableCellRenderer {
    private static final Color GREEN = new Color(222, 244, 230);
    private static final Color ORANGE = new Color(253, 237, 213);
    private static final Color RED = new Color(251, 222, 222);

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (!isSelected) {
            cell.setBackground(colorOf(((ReportTableModel) table.getModel()).reportAt(row)));
        }
        return cell;
    }

    private Color colorOf(DailyReport report) {
        if (StatusColor.of(report) == Theme.GREEN) {
            return GREEN;
        }
        if (StatusColor.of(report) == Theme.RED) {
            return RED;
        }
        return ORANGE;
    }
}
