package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SlotRows extends JPanel {
    private final List<SlotRow> rows = new ArrayList<>();
    private final JPanel list = new JPanel();
    private final JButton addDay = Theme.button("+ Añadir día", Theme.ACCENT, this::addShiftDay);

    public SlotRows() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        add(list);
        add(Box.createVerticalStrut(6));
        add(addDay);
    }

    public void reset(ScheduleType type) {
        rows.clear();
        list.removeAll();
        if (type == ScheduleType.Continuous) {
            addRow(new SlotRow("Franja", LocalTime.of(8, 0), LocalTime.of(15, 0)));
        }
        if (type == ScheduleType.Split) {
            addRow(new SlotRow("Mañana", LocalTime.of(8, 0), LocalTime.of(13, 0)));
            addRow(new SlotRow("Tarde", LocalTime.of(16, 0), LocalTime.of(19, 0)));
        }
        if (type == ScheduleType.Shift) {
            addShiftDay();
        }
        addDay.setVisible(type == ScheduleType.Shift);
        revalidate();
        repaint();
    }

    public List<String> tokens() {
        return rows.stream().map(SlotRow::token).toList();
    }

    private void addShiftDay() {
        addRow(new SlotRow("Día " + (rows.size() + 1), LocalTime.of(6, 0), LocalTime.of(14, 0)).allowingDayOff());
        revalidate();
    }

    private void addRow(SlotRow row) {
        rows.add(row);
        list.add(row);
    }
}
