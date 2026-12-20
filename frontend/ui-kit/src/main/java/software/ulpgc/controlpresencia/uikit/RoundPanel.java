package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class RoundPanel extends JPanel {
    private static final int ARC = 28;
    private final Color color;

    public RoundPanel(Color color) {
        this.color = color;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public RoundPanel() {
        this(Theme.CARD);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(color);
        g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, ARC, ARC);
        g.setColor(Theme.LINE);
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, ARC, ARC);
        g.dispose();
        super.paintComponent(graphics);
    }
}
