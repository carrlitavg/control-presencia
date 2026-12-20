package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class SchedulesSection implements Section {
    private final ScheduleClient schedules;
    private final JComboBox<Schedule> scheduleBox = new JComboBox<>();
    private final WeekPreview preview;
    private final JTextField holidayField = Theme.field("Festivo (AAAA-MM-DD)", 12);

    public SchedulesSection(ScheduleClient schedules) {
        this.schedules = schedules;
        this.preview = new WeekPreview(schedules);
        scheduleBox.addActionListener(e -> showWeek());
    }

    @Override
    public JComponent view() {
        return Theme.columns(new ScheduleForm(schedules, this::refresh), week());
    }

    @Override
    public void refresh() {
        scheduleBox.removeAllItems();
        schedules.all().forEach(scheduleBox::addItem);
    }

    private RoundPanel week() {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(0, 12));
        card.add(Theme.rounded(scheduleBox), BorderLayout.NORTH);
        card.add(preview, BorderLayout.CENTER);
        card.add(holidayForm(), BorderLayout.SOUTH);
        return card;
    }

    private JPanel holidayForm() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setOpaque(false);
        panel.add(holidayField);
        panel.add(Theme.button("Añadir festivo", Theme.ACCENT, () -> ErrorReporter.run(panel, this::addHoliday)));
        return panel;
    }

    private void addHoliday() {
        schedules.addHoliday(((Schedule) scheduleBox.getSelectedItem()).id(), LocalDate.parse(holidayField.getText().trim()));
        holidayField.setText("");
        showWeek();
    }

    private void showWeek() {
        if (scheduleBox.getSelectedItem() != null) {
            ErrorReporter.run(preview, () -> preview.show((Schedule) scheduleBox.getSelectedItem()));
        }
    }
}
