package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class Icons {
    private static final int SIZE = 18;

    public static Icon clock() {
        return icon(g -> {
            g.drawOval(2, 2, 14, 14);
            g.drawLine(9, 5, 9, 9);
            g.drawLine(9, 9, 12, 11);
        });
    }

    public static Icon list() {
        return icon(g -> {
            g.drawLine(6, 4, 16, 4);
            g.drawLine(6, 9, 16, 9);
            g.drawLine(6, 14, 16, 14);
            g.fillOval(1, 3, 3, 3);
            g.fillOval(1, 8, 3, 3);
            g.fillOval(1, 13, 3, 3);
        });
    }

    public static Icon person() {
        return icon(g -> {
            g.fillOval(6, 1, 7, 7);
            g.fillArc(2, 10, 15, 16, 0, 180);
        });
    }

    public static Icon people() {
        return icon(g -> {
            g.fillOval(2, 3, 6, 6);
            g.fillArc(0, 11, 10, 12, 0, 180);
            g.fillOval(10, 2, 6, 6);
            g.fillArc(8, 10, 10, 12, 0, 180);
        });
    }

    public static Icon pen() {
        return icon(g -> {
            g.drawPolygon(new int[]{3, 12, 15, 6, 2}, new int[]{12, 3, 6, 15, 16}, 5);
            g.drawLine(10, 5, 13, 8);
        });
    }

    public static Icon alert() {
        return icon(g -> {
            g.drawPolygon(new int[]{9, 17, 1}, new int[]{2, 16, 16}, 3);
            g.drawLine(9, 7, 9, 10);
            g.drawLine(9, 13, 9, 13);
        });
    }

    public static Icon today() {
        return icon(g -> {
            g.drawRoundRect(2, 3, 14, 13, 4, 4);
            g.drawLine(2, 7, 16, 7);
            g.fillOval(7, 9, 4, 4);
        });
    }

    public static Icon bars() {
        return icon(g -> {
            g.drawLine(2, 4, 16, 4);
            g.drawLine(2, 9, 16, 9);
            g.drawLine(2, 14, 16, 14);
        });
    }

    public static Icon exit() {
        return icon(g -> {
            g.drawLine(3, 9, 14, 9);
            g.drawLine(10, 5, 14, 9);
            g.drawLine(10, 13, 14, 9);
        });
    }

    private static Icon icon(Consumer<Graphics2D> drawing) {
        return new Icon() {
            @Override
            public void paintIcon(Component component, Graphics graphics, int x, int y) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(component.getForeground());
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.translate(x, y);
                drawing.accept(g);
                g.dispose();
            }

            @Override
            public int getIconWidth() {
                return SIZE;
            }

            @Override
            public int getIconHeight() {
                return SIZE;
            }
        };
    }
}
