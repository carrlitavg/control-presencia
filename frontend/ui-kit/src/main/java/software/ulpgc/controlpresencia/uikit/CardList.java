package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class CardList extends JScrollPane {
    private final JPanel cards = new JPanel();

    public CardList() {
        cards.setLayout(new BoxLayout(cards, BoxLayout.Y_AXIS));
        cards.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        setViewportView(cards);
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
}
