package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;

import javax.swing.table.AbstractTableModel;
import java.time.Duration;
import java.util.List;

public class ReportTableModel extends AbstractTableModel {
    private static final String[] COLUMNS = {"Empleado", "Fecha", "Incidencias", "Trabajado", "Respecto a su horario", "Cambio de hora"};
    private List<DailyReport> reports = List.of();
    private List<Employee> employees = List.of();

    public void show(List<DailyReport> reports, List<Employee> employees) {
        this.reports = reports;
        this.employees = employees;
        fireTableDataChanged();
    }

    public DailyReport reportAt(int row) {
        return reports.get(row);
    }

    @Override
    public int getRowCount() {
        return reports.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNS[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        return List.of(nameOf(reportAt(row).employeeId()), reportAt(row).date(), incidentsOf(reportAt(row)),
                textOf(reportAt(row).worked()), ReportText.balanceOf(reportAt(row).balance()), timeChangeOf(reportAt(row))).get(column);
    }

    private String nameOf(String employeeId) {
        return ReportText.nameOf(employeeId, employees);
    }

    private String incidentsOf(DailyReport report) {
        return ReportText.incidentsOf(report);
    }

    private String timeChangeOf(DailyReport report) {
        if (report.timeChange().isZero()) {
            return "";
        }
        return textOf(report.timeChange());
    }

    private String textOf(Duration duration) {
        return ReportText.durationOf(duration);
    }
}
