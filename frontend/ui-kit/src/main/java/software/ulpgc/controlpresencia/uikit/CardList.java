package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class CardList extends JScrollPane {
    private final JPanel cards = new WidthTrackingPanel();

    public CardList() {
        cards.setLayout(new BoxLayout(cards, BoxLayout.Y_AXIS));
        cards.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        cards.setOpaque(false);
        setViewportView(cards);
        setOpaque(false);
        getViewport().setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        getVerticalScrollBar().setUnitIncrement(16);
    }

    public void clear() {
        cards.removeAll();
        refreshView();
    }

    public void add(RoundPanel card) {
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        cards.add(card);
        cards.add(Box.createVerticalStrut(10));
        refreshView();
    }

    private void refreshView() {
        cards.revalidate();
        cards.repaint();
    }

    private static class WidthTrackingPanel extends JPanel implements Scrollable {
        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
            return visible.height;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
