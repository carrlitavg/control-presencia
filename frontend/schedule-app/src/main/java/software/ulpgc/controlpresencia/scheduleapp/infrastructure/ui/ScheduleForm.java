package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ScheduleForm extends RoundPanel {
    private final ScheduleClient schedules;
    private final Runnable afterCreation;
    private final JTextField nameField = Theme.field("Nombre del horario", 16);
    private final JComboBox<ScheduleType> typeBox = new JComboBox<>(ScheduleType.values());
    private final JTextField slotsField = Theme.field("", 16);
    private final JTextField shiftStartField = Theme.field("Inicio de la rotación (AAAA-MM-DD)", 16);
    private final Map<DayOfWeek, JToggleButton> dayButtons = new EnumMap<>(DayOfWeek.class);
    private final JTextField holidaysField = Theme.field("Festivos: 2026-12-25, 2027-01-01", 16);

    public ScheduleForm(ScheduleClient schedules, Runnable afterCreation) {
        this.schedules = schedules;
        this.afterCreation = afterCreation;
        add(Theme.title("Nuevo horario"));
        add(Box.createVerticalStrut(14));
        addAll(nameField, Theme.rounded(typeBox), slotsField, shiftStartField, days(), holidaysField);
        add(Theme.button("Crear horario", Theme.ACCENT, () -> ErrorReporter.run(this, this::create)));
        typeBox.addActionListener(e -> showType());
        showType();
    }

    private void addAll(JComponent... components) {
        for (JComponent component : components) {
            add(component);
            add(Box.createVerticalStrut(10));
        }
    }

    private JPanel days() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        panel.setOpaque(false);
        Arrays.stream(DayOfWeek.values()).forEach(day -> panel.add(dayButton(day)));
        return panel;
    }

    private JToggleButton dayButton(DayOfWeek day) {
        JToggleButton button = new JToggleButton(day.getDisplayName(TextStyle.NARROW, Locale.of("es")));
        button.putClientProperty("JButton.buttonType", "roundRect");
        button.setFocusable(false);
        dayButtons.put(day, button);
        return button;
    }

    private void showType() {
        slotsField.putClientProperty("JTextField.placeholderText", "Franjas: " + exampleOf((ScheduleType) typeBox.getSelectedItem()));
        slotsField.repaint();
        shiftStartField.setVisible(typeBox.getSelectedItem() == ScheduleType.Shift);
        revalidate();
    }

    private String exampleOf(ScheduleType type) {
        if (type == ScheduleType.Continuous) {
            return "08:00-15:00";
        }
        if (type == ScheduleType.Split) {
            return "08:00-13:00, 16:00-19:00";
        }
        return "06:00-14:00, 14:00-22:00, libre";
    }

    private void create() {
        schedules.define(draft());
        nameField.setText("");
        slotsField.setText("");
        holidaysField.setText("");
        afterCreation.run();
    }

    private ScheduleDraft draft() {
        return new ScheduleDraft(nameField.getText().trim(), (ScheduleType) typeBox.getSelectedItem(), tokensOf(slotsField),
                shiftStart(), selectedDays(), holidays());
    }

    private LocalDate shiftStart() {
        if (shiftStartField.getText().isBlank()) {
            return LocalDate.now();
        }
        return LocalDate.parse(shiftStartField.getText().trim());
    }

    private Set<DayOfWeek> selectedDays() {
        return dayButtons.keySet().stream().filter(day -> dayButtons.get(day).isSelected()).collect(Collectors.toSet());
    }

    private Set<LocalDate> holidays() {
        return tokensOf(holidaysField).stream().map(LocalDate::parse).collect(Collectors.toSet());
    }

    private List<String> tokensOf(JTextField field) {
        return Arrays.stream(field.getText().split(",")).map(String::trim).filter(token -> !token.isEmpty()).toList();
    }
}
