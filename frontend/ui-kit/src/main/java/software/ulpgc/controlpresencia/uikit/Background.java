package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ContainerEvent;
import java.awt.geom.Point2D;

public class Background extends JPanel {
    private static final Color CENTER = new Color(0xF4F7FF);
    private static final Color BLUE = new Color(0xE6EDFF);
    private static final Color LAVENDER = new Color(0xEADFFB);
    private static final Color PEACH = new Color(0xF6E4EC);

    public Background() {
        super(new BorderLayout());
        Toolkit.getDefaultToolkit().addAWTEventListener(event -> seeThrough((ContainerEvent) event), AWTEvent.CONTAINER_EVENT_MASK);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setPaint(gradient());
        g.fillRect(0, 0, getWidth(), getHeight());
        g.dispose();
    }

    private void seeThrough(ContainerEvent event) {
        if (event.getID() == ContainerEvent.COMPONENT_ADDED && SwingUtilities.isDescendingFrom(event.getChild(), this)) {
            seeThrough(event.getChild());
        }
    }

    private void seeThrough(Component component) {
        if (component instanceof JPanel || component instanceof JScrollPane || component instanceof JViewport) {
            ((JComponent) component).setOpaque(false);
        }
        if (component instanceof Container container) {
            for (Component child : container.getComponents()) {
                seeThrough(child);
            }
        }
    }

    private RadialGradientPaint gradient() {
        return new RadialGradientPaint(center(), radius(), new float[]{0f, 0.45f, 0.8f, 1f}, new Color[]{CENTER, BLUE, LAVENDER, PEACH});
    }

    private Point2D center() {
        return new Point2D.Float(getWidth() * 0.55f, getHeight() * 0.35f);
    }

    private float radius() {
        return Math.max(getWidth(), getHeight()) * 0.75f;
    }
}
