package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.ReportClient;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReportsSection implements Section {
    private final EmployeeClient employees;
    private final ReportClient reports;
    private final ZoneId zone;
    private final JComboBox<Employee> employeeBox = new JComboBox<>();
    private final JTextField fromField = Theme.field("Desde (AAAA-MM-DD)", 10);
    private final JTextField toField = Theme.field("Hasta (AAAA-MM-DD)", 10);
    private final ReportTableModel table = new ReportTableModel();
    private final JLabel errorLabel = Theme.label(" ", 14f, Font.BOLD, Theme.RED);

    public ReportsSection(EmployeeClient employees, ReportClient reports, ZoneId zone) {
        this.employees = employees;
        this.reports = reports;
        this.zone = zone;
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
        employeeBox.removeAllItems();
        employeeBox.addItem(Employee.EVERYONE);
        employees.all().forEach(employeeBox::addItem);
        fromField.setText(LocalDate.now(zone).minusDays(6).toString());
        toField.setText(LocalDate.now(zone).toString());
    }

    private RoundPanel filters() {
        RoundPanel card = new RoundPanel();
        card.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 0));
        employeeBox.setPreferredSize(new Dimension(180, 36));
        card.add(employeeBox);
        card.add(fromField);
        card.add(toField);
        card.add(Theme.button("Consultar", Theme.ACCENT, this::consult));
        return card;
    }

    private RoundPanel tableCard() {
        JTable view = new JTable(table);
        view.setDefaultRenderer(Object.class, new IncidentColorRenderer());
        view.getColumnModel().getColumn(2).setPreferredWidth(240);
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
        } catch (RequestFailedException | DateTimeParseException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private List<DailyReport> reportsOfSelected() {
        if (employeeBox.getSelectedItem() == Employee.EVERYONE) {
            return reports.reportsOfEveryone(LocalDate.parse(fromField.getText()), LocalDate.parse(toField.getText()), zone);
        }
        return reports.reportsOf(((Employee) employeeBox.getSelectedItem()).id(), LocalDate.parse(fromField.getText()), LocalDate.parse(toField.getText()), zone);
    }
}
