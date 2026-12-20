package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.ClockingClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class HistorySection implements Section {
    private static final DateTimeFormatter MOMENT = DateTimeFormatter.ofPattern("EEEE d MMM yyyy · HH:mm:ss", Locale.of("es"));
    private final ClockingClient clockings;
    private final EmployeeSession session;
    private final CardList list = new CardList();

    public HistorySection(ClockingClient clockings, EmployeeSession session) {
        this.clockings = clockings;
        this.session = session;
    }

    @Override
    public JComponent view() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.add(Theme.title("Mis fichajes"), BorderLayout.NORTH);
        panel.add(list, BorderLayout.CENTER);
        return panel;
    }

    @Override
    public void refresh() {
        list.clear();
        clockings.historyOf(session.employee().id()).reversed().forEach(clocking -> list.add(cardOf(clocking)));
    }

    private RoundPanel cardOf(Clocking clocking) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout());
        card.add(Theme.label(clocking.type().toString(), 15f, Font.BOLD, colorOf(clocking.type())), BorderLayout.WEST);
        card.add(Theme.label(clocking.moment().format(MOMENT), 14f, Font.PLAIN, Theme.TEXT), BorderLayout.EAST);
        return card;
    }

    private Color colorOf(ClockingType type) {
        if (type == ClockingType.In) {
            return Theme.GREEN;
        }
        return Theme.RED;
    }
}
