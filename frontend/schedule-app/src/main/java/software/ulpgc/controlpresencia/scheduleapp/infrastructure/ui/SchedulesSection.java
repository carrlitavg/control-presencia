package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.DateField;
import software.ulpgc.controlpresencia.uikit.RefreshingComboBox;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;
import software.ulpgc.controlpresencia.uikit.ViewSwitcher;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class SchedulesSection implements Section {
    private final ScheduleClient schedules;
    private final WeekPreview preview;
    private final RefreshingComboBox<Schedule> scheduleBox;
    private final DateField holidayField = new DateField(LocalDate.now());

    public SchedulesSection(ScheduleClient schedules) {
        this.schedules = schedules;
        this.preview = new WeekPreview(schedules);
        this.scheduleBox = new RefreshingComboBox<>(() -> ErrorReporter.listOrNone(preview, schedules::all), "No hay horarios todavía");
        scheduleBox.addActionListener(e -> showWeek());
    }

    @Override
    public JComponent view() {
        return new ViewSwitcher("Ver horarios", week(), "Nuevo horario", new ScheduleForm(schedules, this::refresh));
    }

    @Override
    public void refresh() {
        scheduleBox.reload();
        showWeek();
    }

    private RoundPanel week() {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(0, 12));
        card.add(scheduleBox, BorderLayout.NORTH);
        card.add(preview, BorderLayout.CENTER);
        card.add(holidayForm(), BorderLayout.SOUTH);
        return card;
    }

    private JPanel holidayForm() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setOpaque(false);
        panel.add(Theme.subtitle("Festivo"));
        panel.add(holidayField);
        panel.add(Theme.button("Añadir festivo", Theme.ACCENT, () -> ErrorReporter.run(panel, this::addHoliday)));
        return panel;
    }

    private void addHoliday() {
        if (scheduleBox.selected() == null) {
            ErrorReporter.show(preview, "Primero elige un horario");
            return;
        }
        schedules.addHoliday(scheduleBox.selected().id(), holidayField.date());
        showWeek();
    }

    private void showWeek() {
        if (scheduleBox.selected() != null) {
            ErrorReporter.run(preview, () -> preview.show(scheduleBox.selected()));
        }
    }
}
