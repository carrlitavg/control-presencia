package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ClockingClient;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.AppWindow;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;

public class ProfileSection implements Section {
    private final EmployeeClient employees;
    private final ClockingClient clockings;
    private final ClockingMessage message;
    private final EmployeeSession session;
    private final JLabel initialLabel = Theme.label("", 34f, Font.BOLD, Color.WHITE);
    private final JLabel nameLabel = Theme.title("");
    private final JLabel teamsLabel = Theme.subtitle("");
    private final JLabel scheduleLabel = Theme.label("", 15f, Font.PLAIN, Theme.ACCENT);
    private final JLabel countLabel = Theme.subtitle("");

    public ProfileSection(EmployeeClient employees, ClockingClient clockings, ClockingMessage message, EmployeeSession session) {
        this.employees = employees;
        this.clockings = clockings;
        this.message = message;
        this.session = session;
    }

    @Override
    public JComponent view() {
        RoundPanel card = new RoundPanel();
        card.setPreferredSize(new Dimension(420, 330));
        card.add(avatar());
        card.add(Box.createVerticalStrut(14));
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(teamsLabel);
        card.add(Box.createVerticalStrut(20));
        card.add(scheduleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(countLabel);
        return AppWindow.centered(card);
    }

    @Override
    public void refresh() {
        initialLabel.setText(session.employee().name().substring(0, 1).toUpperCase());
        nameLabel.setText(session.employee().name());
        teamsLabel.setText(teamsText());
        scheduleLabel.setText(message.today(session.employee()));
        countLabel.setText(clockings.historyOf(session.employee().id()).size() + " fichajes registrados");
    }

    private String teamsText() {
        if (employees.teamsOf(session.employee().id()).isEmpty()) {
            return "Sin equipo";
        }
        return "Equipo: " + String.join(", ", employees.teamsOf(session.employee().id()));
    }

    private RoundPanel avatar() {
        RoundPanel circle = new RoundPanel(Theme.ACCENT);
        circle.setLayout(new GridBagLayout());
        circle.setMaximumSize(new Dimension(76, 76));
        circle.setPreferredSize(new Dimension(76, 76));
        circle.add(initialLabel);
        return circle;
    }
}
