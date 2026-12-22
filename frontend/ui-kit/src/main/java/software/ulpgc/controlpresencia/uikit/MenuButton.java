package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class MenuButton extends JButton {
    private final String label;

    public MenuButton(String label, Icon icon) {
        super(icon);
        this.label = label;
        setBackground(Theme.ACCENT);
        setBorderPainted(false);
        setFocusable(false);
        setIconTextGap(14);
        setFont(getFont().deriveFont(Font.BOLD, 15f));
        setAlignmentX(LEFT_ALIGNMENT);
        setMargin(new Insets(10, 14, 10, 14));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        select(false);
        open();
    }

    public void open() {
        setText(label);
        setHorizontalAlignment(SwingConstants.LEFT);
    }

    public void close() {
        setText("");
        setHorizontalAlignment(SwingConstants.CENTER);
    }

    public void select(boolean selected) {
        setContentAreaFilled(selected);
        setForeground(colorOf(selected));
    }

    private Color colorOf(boolean selected) {
        if (selected) {
            return Color.WHITE;
        }
        return Theme.TEXT;
    }
}
