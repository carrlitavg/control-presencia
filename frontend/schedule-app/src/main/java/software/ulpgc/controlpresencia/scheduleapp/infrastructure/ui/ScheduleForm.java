package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.DateField;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ScheduleForm extends RoundPanel {
    private final ScheduleClient schedules;
    private final Runnable afterCreation;
    private final JTextField nameField = Theme.field("Nombre del horario", 16);
    private final JComboBox<ScheduleType> typeBox = new JComboBox<>(ScheduleType.values());
    private final SlotRows slotRows = new SlotRows();
    private final DateField shiftStartField = new DateField(LocalDate.now());
    private final JPanel shiftStart = labelled("La rotación empieza el", shiftStartField);
    private final Map<DayOfWeek, JToggleButton> dayButtons = new EnumMap<>(DayOfWeek.class);
    private final HolidaysPicker holidaysPicker = new HolidaysPicker();

    public ScheduleForm(ScheduleClient schedules, Runnable afterCreation) {
        this.schedules = schedules;
        this.afterCreation = afterCreation;
        add(Theme.title("Nuevo horario"));
        add(Box.createVerticalStrut(14));
        addAll(nameField, Theme.rounded(typeBox), slotRows, shiftStart, Theme.subtitle("Días que se trabaja"), days(), holidaysPicker);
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

    private static JPanel labelled(String text, JComponent component) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        panel.setOpaque(false);
        panel.add(Theme.subtitle(text));
        panel.add(component);
        return panel;
    }

    private void showType() {
        slotRows.reset((ScheduleType) typeBox.getSelectedItem());
        shiftStart.setVisible(typeBox.getSelectedItem() == ScheduleType.Shift);
        revalidate();
    }

    private void create() {
        schedules.define(draft());
        nameField.setText("");
        holidaysPicker.clear();
        afterCreation.run();
    }

    private ScheduleDraft draft() {
        return new ScheduleDraft(nameField.getText().trim(), (ScheduleType) typeBox.getSelectedItem(), slotRows.tokens(),
                shiftStartField.date(), selectedDays(), holidaysPicker.holidays());
    }

    private Set<DayOfWeek> selectedDays() {
        return dayButtons.keySet().stream().filter(day -> dayButtons.get(day).isSelected()).collect(Collectors.toSet());
    }
}
