package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class RecentClockings extends RoundPanel {
    private static final int SHOWN = 4;
    private static final DateTimeFormatter MOMENT = DateTimeFormatter.ofPattern("EEEE d · HH:mm", Locale.of("es"));
    private final JPanel rows = new JPanel(new GridLayout(SHOWN, 1, 0, 8));

    public RecentClockings() {
        setLayout(new BorderLayout(0, 14));
        setPreferredSize(new Dimension(320, 330));
        add(Theme.label("Tus últimos fichajes", 16f, Font.BOLD, Theme.TEXT), BorderLayout.NORTH);
        add(rows, BorderLayout.CENTER);
    }

    public void show(List<Clocking> history) {
        rows.removeAll();
        history.reversed().stream().limit(SHOWN).forEach(clocking -> rows.add(rowOf(clocking)));
        rows.revalidate();
        rows.repaint();
    }

    private JPanel rowOf(Clocking clocking) {
        JPanel row = new JPanel(new BorderLayout());
        row.add(Theme.label(clocking.type().toString(), 15f, Font.BOLD, colorOf(clocking.type())), BorderLayout.WEST);
        row.add(Theme.label(clocking.moment().format(MOMENT), 14f, Font.PLAIN, Theme.MUTED), BorderLayout.EAST);
        return row;
    }

    private Color colorOf(ClockingType type) {
        if (type == ClockingType.In) {
            return Theme.GREEN;
        }
        return Theme.RED;
    }
}
