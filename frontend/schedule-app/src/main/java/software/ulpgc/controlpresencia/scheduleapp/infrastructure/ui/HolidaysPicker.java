package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.uikit.DateField;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.TreeSet;

public class HolidaysPicker extends JPanel {
    private static final DateTimeFormatter SHORT = DateTimeFormatter.ofPattern("dd/MM");
    private final Set<LocalDate> holidays = new TreeSet<>();
    private final DateField dateField = new DateField(LocalDate.now());
    private final JPanel chips = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 2));

    public HolidaysPicker() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        row.setOpaque(false);
        row.add(Theme.subtitle("Festivo"));
        row.add(dateField);
        row.add(Theme.button("+ Añadir", Theme.ACCENT, this::addHoliday));
        chips.setOpaque(false);
        add(row);
        add(chips);
    }

    public Set<LocalDate> holidays() {
        return Set.copyOf(holidays);
    }

    public void clear() {
        holidays.clear();
        showChips();
    }

    private void addHoliday() {
        holidays.add(dateField.date());
        showChips();
    }

    private void removeHoliday(LocalDate holiday) {
        holidays.remove(holiday);
        showChips();
    }

    private void showChips() {
        chips.removeAll();
        holidays.forEach(holiday -> chips.add(chipOf(holiday)));
        chips.revalidate();
        chips.repaint();
    }

    private JButton chipOf(LocalDate holiday) {
        JButton chip = new JButton(holiday.format(SHORT) + "  ✕");
        chip.putClientProperty("JButton.buttonType", "roundRect");
        chip.setFocusable(false);
        chip.setToolTipText("Quitar este festivo");
        chip.addActionListener(e -> removeHoliday(holiday));
        return chip;
    }
}
