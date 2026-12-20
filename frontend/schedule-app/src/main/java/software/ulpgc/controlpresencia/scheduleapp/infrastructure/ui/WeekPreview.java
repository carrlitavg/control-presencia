package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class WeekPreview extends JPanel {
    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEEE d", Locale.of("es"));
    private final ScheduleClient schedules;

    public WeekPreview(ScheduleClient schedules) {
        super(new GridLayout(7, 1, 0, 6));
        this.schedules = schedules;
        setOpaque(false);
    }

    public void show(Schedule schedule) {
        removeAll();
        LocalDate.now().datesUntil(LocalDate.now().plusDays(7)).forEach(date -> add(dayOf(schedule, date)));
        revalidate();
        repaint();
    }

    private RoundPanel dayOf(Schedule schedule, LocalDate date) {
        List<TimeSlot> slots = schedules.slotsOf(schedule.id(), date);
        RoundPanel day = new RoundPanel(Theme.BACKGROUND);
        day.setLayout(new BorderLayout());
        day.setBorder(BorderFactory.createEmptyBorder(4, 16, 4, 16));
        day.add(Theme.label(date.format(DAY), 14f, Font.BOLD, Theme.TEXT), BorderLayout.WEST);
        day.add(slotsLabel(slots), BorderLayout.EAST);
        return day;
    }

    private JLabel slotsLabel(List<TimeSlot> slots) {
        if (slots.isEmpty()) {
            return Theme.label("Libre", 14f, Font.PLAIN, Theme.MUTED);
        }
        return Theme.label(slots.stream().map(TimeSlot::toString).collect(Collectors.joining("  ·  ")), 14f, Font.BOLD, Theme.GREEN);
    }
}
