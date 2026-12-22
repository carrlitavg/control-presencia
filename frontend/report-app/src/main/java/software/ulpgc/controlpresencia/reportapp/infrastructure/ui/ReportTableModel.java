package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportTableModel extends AbstractTableModel {
    private static final String[] COLUMNS = {"Empleado", "Fecha", "Incidencias", "Trabajado", "Respecto a su horario", "Cambio de hora"};
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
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
        return rowOf(reportAt(row)).get(column);
    }

    private List<String> rowOf(DailyReport report) {
        return List.of(ReportText.nameOf(report.employeeId(), employees), report.date().format(DATE), ReportText.incidentsOf(report),
                ReportText.durationOf(report.worked()), ReportText.balanceOf(report.balance()), timeChangeOf(report));
    }

    private String timeChangeOf(DailyReport report) {
        if (report.timeChange().isZero()) {
            return "";
        }
        return ReportText.durationOf(report.timeChange());
    }
}
