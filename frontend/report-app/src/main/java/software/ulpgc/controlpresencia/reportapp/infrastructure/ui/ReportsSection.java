package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.ReportClient;
import software.ulpgc.controlpresencia.uikit.BackgroundTask;
import software.ulpgc.controlpresencia.uikit.DateField;
import software.ulpgc.controlpresencia.uikit.RefreshingComboBox;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class ReportsSection implements Section {
    private static final List<Integer> WIDTHS = List.of(150, 110, 200, 100, 180, 130);
    private final EmployeeClient employees;
    private final ReportClient reports;
    private final ZoneId zone;
    private final RefreshingComboBox<Employee> employeeBox = new RefreshingComboBox<>(this::everyoneAndEmployees, "No hay empleados todavía");
    private final DateField fromField;
    private final DateField toField;
    private final ReportTableModel table = new ReportTableModel();
    private final JLabel messageLabel = Theme.label(" ", 14f, Font.BOLD, Theme.MUTED);
    private List<Employee> staff = List.of();

    public ReportsSection(EmployeeClient employees, ReportClient reports, ZoneId zone) {
        this.employees = employees;
        this.reports = reports;
        this.zone = zone;
        this.fromField = new DateField(LocalDate.now(zone).minusDays(6));
        this.toField = new DateField(LocalDate.now(zone));
    }

    @Override
    public JComponent view() {
        JPanel panel = Theme.panel(new BorderLayout(0, 14));
        panel.add(filters(), BorderLayout.NORTH);
        panel.add(tableCard(), BorderLayout.CENTER);
        panel.add(messageLabel, BorderLayout.SOUTH);
        return panel;
    }

    @Override
    public void refresh() {
        employeeBox.reload();
    }

    private RoundPanel filters() {
        RoundPanel card = new RoundPanel();
        card.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 0));
        employeeBox.setPreferredSize(new Dimension(180, 36));
        card.add(employeeBox);
        card.add(Theme.subtitle("Desde"));
        card.add(fromField);
        card.add(Theme.subtitle("Hasta"));
        card.add(toField);
        card.add(Theme.button("Consultar", Theme.ACCENT, this::consult));
        return card;
    }

    private RoundPanel tableCard() {
        JTable view = new JTable(table);
        view.setDefaultRenderer(Object.class, new IncidentColorRenderer());
        for (int column = 0; column < WIDTHS.size(); column++) {
            view.getColumnModel().getColumn(column).setPreferredWidth(WIDTHS.get(column));
        }
        view.setShowVerticalLines(false);
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout());
        card.add(Theme.scroll(view));
        return card;
    }

    private void consult() {
        Employee employee = employeeBox.selected();
        LocalDate from = fromField.date();
        LocalDate to = toField.date();
        messageLabel.setText("Consultando...");
        new BackgroundTask<>(() -> reportsOf(employee, from, to), this::show, messageLabel::setText).execute();
    }

    private void show(List<DailyReport> found) {
        table.show(found, staff);
        messageLabel.setText(summaryOf(found));
    }

    private String summaryOf(List<DailyReport> found) {
        if (found.isEmpty()) {
            return "No hay días con horario en esas fechas";
        }
        return "Jornadas encontradas: " + found.size();
    }

    private List<DailyReport> reportsOf(Employee employee, LocalDate from, LocalDate to) {
        staff = employees.all();
        if (employee == Employee.EVERYONE) {
            return reports.reportsOfEveryone(from, to, zone);
        }
        return reports.reportsOf(employee.id(), from, to, zone);
    }

    private List<Employee> everyoneAndEmployees() {
        List<Employee> list = new ArrayList<>(List.of(Employee.EVERYONE));
        try {
            list.addAll(employees.all());
        } catch (RequestFailedException e) {
            messageLabel.setText(e.getMessage());
        }
        return list;
    }
}
