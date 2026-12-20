package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import software.ulpgc.controlpresencia.reportapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.reportapp.architecture.ports.ReportClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class TodaySection implements Section {
    private final EmployeeClient employees;
    private final ReportClient reports;
    private final ZoneId zone;
    private final CardList list = new CardList();
    private final JLabel summaryLabel = Theme.subtitle("");

    public TodaySection(EmployeeClient employees, ReportClient reports, ZoneId zone) {
        this.employees = employees;
        this.reports = reports;
        this.zone = zone;
    }

    @Override
    public JComponent view() {
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.add(Theme.title("Hoy"));
        header.add(summaryLabel);
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.add(header, BorderLayout.NORTH);
        panel.add(list, BorderLayout.CENTER);
        return panel;
    }

    @Override
    public void refresh() {
        list.clear();
        try {
            show(reports.reportsOfEveryone(LocalDate.now(zone), LocalDate.now(zone), zone), employees.all());
        } catch (RequestFailedException e) {
            summaryLabel.setText(e.getMessage());
        }
    }

    private void show(List<DailyReport> today, List<Employee> all) {
        summaryLabel.setText(today.stream().filter(report -> report.incidents().isEmpty()).count() + " de " + today.size() + " sin incidencias");
        today.forEach(report -> list.add(cardOf(report, all)));
    }

    private RoundPanel cardOf(DailyReport report, List<Employee> all) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(16, 0));
        card.add(Theme.label("●", 22f, Font.BOLD, StatusColor.of(report)), BorderLayout.WEST);
        card.add(nameAndIncidents(report, all), BorderLayout.CENTER);
        card.add(hours(report), BorderLayout.EAST);
        return card;
    }

    private JPanel nameAndIncidents(DailyReport report, List<Employee> all) {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setOpaque(false);
        panel.add(left(Theme.label(ReportText.nameOf(report.employeeId(), all), 16f, Font.BOLD, Theme.TEXT)));
        panel.add(left(Theme.label(ReportText.incidentsOf(report), 14f, Font.PLAIN, StatusColor.of(report))));
        return panel;
    }

    private JPanel hours(DailyReport report) {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setOpaque(false);
        panel.add(right(Theme.label("Trabajado: " + ReportText.durationOf(report.worked()), 14f, Font.PLAIN, Theme.TEXT)));
        panel.add(right(Theme.label(ReportText.balanceOf(report.balance()), 14f, Font.PLAIN, Theme.MUTED)));
        return panel;
    }

    private JLabel left(JLabel label) {
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }

    private JLabel right(JLabel label) {
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        return label;
    }
}
