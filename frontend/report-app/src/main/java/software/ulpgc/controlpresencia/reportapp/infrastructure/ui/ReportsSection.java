package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.ReportClient;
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
    private final EmployeeClient employees;
    private final ReportClient reports;
    private final ZoneId zone;
    private final RefreshingComboBox<Employee> employeeBox = new RefreshingComboBox<>(this::everyoneAndEmployees, "No hay empleados todavía");
    private final DateField fromField;
    private final DateField toField;
    private final ReportTableModel table = new ReportTableModel();
    private final JLabel errorLabel = Theme.label(" ", 14f, Font.BOLD, Theme.RED);

    public ReportsSection(EmployeeClient employees, ReportClient reports, ZoneId zone) {
        this.employees = employees;
        this.reports = reports;
        this.zone = zone;
        this.fromField = new DateField(LocalDate.now(zone).minusDays(6));
        this.toField = new DateField(LocalDate.now(zone));
    }

    @Override
    public JComponent view() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.add(filters(), BorderLayout.NORTH);
        panel.add(tableCard(), BorderLayout.CENTER);
        panel.add(errorLabel, BorderLayout.SOUTH);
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
        view.getColumnModel().getColumn(2).setPreferredWidth(240);
        view.getColumnModel().getColumn(4).setPreferredWidth(200);
        view.setShowVerticalLines(false);
        JScrollPane scroll = new JScrollPane(view);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout());
        card.add(scroll);
        return card;
    }

    private void consult() {
        try {
            table.show(reportsOfSelected(), employees.all());
            errorLabel.setText(" ");
        } catch (RequestFailedException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private List<DailyReport> reportsOfSelected() {
        if (employeeBox.selected() == Employee.EVERYONE) {
            return reports.reportsOfEveryone(fromField.date(), toField.date(), zone);
        }
        return reports.reportsOf(employeeBox.selected().id(), fromField.date(), toField.date(), zone);
    }

    private List<Employee> everyoneAndEmployees() {
        List<Employee> list = new ArrayList<>(List.of(Employee.EVERYONE));
        try {
            list.addAll(employees.all());
        } catch (RequestFailedException e) {
            errorLabel.setText(e.getMessage());
        }
        return list;
    }
}
