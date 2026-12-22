package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ClockingClient;
import software.ulpgc.controlpresencia.uikit.AppWindow;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ClockSection implements Section {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", Locale.of("es"));
    private final ClockingClient clockings;
    private final ClockingMessage message;
    private final EmployeeSession session;
    private final ZoneId zone;
    private final JLabel timeLabel = Theme.label("", 56f, Font.BOLD, Theme.TEXT);
    private final JLabel dateLabel = Theme.subtitle("");
    private final JLabel scheduleLabel = Theme.label("", 15f, Font.PLAIN, Theme.ACCENT);
    private final JLabel messageLabel = Theme.label(" ", 15f, Font.BOLD, Theme.GREEN);
    private final RecentClockings recent = new RecentClockings();

    public ClockSection(ClockingClient clockings, ClockingMessage message, EmployeeSession session, ZoneId zone) {
        this.clockings = clockings;
        this.message = message;
        this.session = session;
        this.zone = zone;
        new Timer(1000, e -> tick()).start();
        tick();
    }

    @Override
    public JComponent view() {
        RoundPanel card = new RoundPanel();
        card.setPreferredSize(new Dimension(460, 330));
        card.add(timeLabel);
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(18));
        card.add(scheduleLabel);
        card.add(Box.createVerticalStrut(26));
        card.add(buttons());
        card.add(Box.createVerticalStrut(22));
        card.add(messageLabel);
        JPanel row = Theme.panel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        row.add(card);
        row.add(recent);
        return AppWindow.centered(row);
    }

    @Override
    public void refresh() {
        try {
            scheduleLabel.setText(message.today(session.employee()));
            show(" ", Theme.GREEN);
            showRecent();
        } catch (RequestFailedException e) {
            show(e.getMessage(), Theme.RED);
        }
    }

    private JPanel buttons() {
        JPanel panel = Theme.panel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        panel.add(big(Theme.button("Entrada", Theme.GREEN, this::clockIn)));
        panel.add(big(Theme.button("Salida", Theme.RED, this::clockOut)));
        return panel;
    }

    private void clockIn() {
        try {
            clockings.clockIn(session.employee().id(), zone);
            show(message.welcome(session.employee()), Theme.GREEN);
            showRecent();
        } catch (RequestFailedException e) {
            show(e.getMessage(), Theme.RED);
        }
    }

    private void clockOut() {
        try {
            clockings.clockOut(session.employee().id(), zone);
            show(message.goodbye(session.employee()), Theme.GREEN);
            showRecent();
        } catch (RequestFailedException e) {
            show(e.getMessage(), Theme.RED);
        }
    }

    private void showRecent() {
        recent.show(clockings.historyOf(session.employee().id()));
    }

    private void show(String text, Color color) {
        messageLabel.setForeground(color);
        messageLabel.setText(text);
    }

    private JButton big(JButton button) {
        button.setMargin(new Insets(12, 34, 12, 34));
        button.setFont(button.getFont().deriveFont(Font.BOLD, 16f));
        return button;
    }

    private void tick() {
        timeLabel.setText(LocalDateTime.now(zone).format(TIME));
        dateLabel.setText(LocalDateTime.now(zone).format(DATE));
    }
}
