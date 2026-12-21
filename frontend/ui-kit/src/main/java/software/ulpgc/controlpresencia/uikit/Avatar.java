package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Avatar extends JComponent {
    private final int size;
    private String initials = " ";

    public Avatar(int size) {
        this.size = size;
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(new Dimension(size, size));
        setMaximumSize(new Dimension(size, size));
    }

    public Avatar show(String name) {
        initials = Arrays.stream(name.trim().split("\\s+")).limit(2).map(word -> word.substring(0, 1).toUpperCase()).collect(Collectors.joining());
        repaint();
        return this;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0, 0, Theme.ACCENT, size, size, Theme.LAVENDER));
        g.fillOval(0, 0, size, size);
        g.setColor(Color.WHITE);
        g.setFont(getFont().deriveFont(Font.BOLD, size * 0.38f));
        paintInitials(g, g.getFontMetrics());
        g.dispose();
    }

    private void paintInitials(Graphics2D g, FontMetrics metrics) {
        g.drawString(initials, (size - metrics.stringWidth(initials)) / 2, (size + metrics.getAscent() - metrics.getDescent()) / 2);
    }
}
