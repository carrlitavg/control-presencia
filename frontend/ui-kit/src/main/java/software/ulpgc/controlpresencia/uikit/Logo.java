package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class Logo extends JComponent {
    private final int size;
    private final Icon icon;

    public Logo(int size, Icon icon) {
        this.size = size;
        this.icon = icon;
        setForeground(Color.WHITE);
        setPreferredSize(new Dimension(size, size));
        setMaximumSize(new Dimension(size, size));
        setAlignmentX(CENTER_ALIGNMENT);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0, 0, Theme.ACCENT, size, size, Theme.LAVENDER));
        g.fillOval(0, 0, size, size);
        double scale = size * 0.5 / icon.getIconWidth();
        g.translate(size / 4.0, size / 4.0);
        g.scale(scale, scale);
        icon.paintIcon(this, g, 0, 0);
        g.dispose();
    }
}
