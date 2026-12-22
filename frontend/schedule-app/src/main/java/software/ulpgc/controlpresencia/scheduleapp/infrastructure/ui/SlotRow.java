package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;
import software.ulpgc.controlpresencia.uikit.Theme;
import software.ulpgc.controlpresencia.uikit.TimeField;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;

public class SlotRow extends JPanel {
    private final TimeField from;
    private final TimeField to;
    private final JCheckBox dayOff = new JCheckBox("Libre");

    public SlotRow(String name, LocalTime start, LocalTime end) {
        super(new FlowLayout(FlowLayout.CENTER, 6, 2));
        setOpaque(false);
        this.from = new TimeField(start);
        this.to = new TimeField(end);
        add(Theme.subtitle(name));
        add(from);
        add(Theme.subtitle("a"));
        add(to);
        dayOff.setOpaque(false);
        dayOff.setVisible(false);
        dayOff.addActionListener(e -> showDayOff());
        add(dayOff);
    }

    public SlotRow allowingDayOff() {
        dayOff.setVisible(true);
        return this;
    }

    public TimeSlot slot() {
        if (dayOff.isSelected()) {
            return TimeSlot.DAY_OFF;
        }
        return new TimeSlot(from.time(), to.time());
    }

    private void showDayOff() {
        from.setEnabled(!dayOff.isSelected());
        to.setEnabled(!dayOff.isSelected());
    }
}
