package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SideMenu extends JPanel {
    private static final int OPEN_WIDTH = 240;
    private static final int CLOSED_WIDTH = 76;
    private final List<JButton> items = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private final JPanel itemColumn = column();
    private final JLabel title = Theme.label("Control de presencia", 14f, Font.BOLD, Theme.TEXT);
    private final Avatar avatar = new Avatar(40);
    private final JLabel user = Theme.label(" ", 14f, Font.BOLD, Theme.TEXT);
    private final JButton logout = new JButton();
    private boolean open = true;
    private int selected;

    public SideMenu(Runnable exit) {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(16, 12, 18, 12));
        add(top(), BorderLayout.NORTH);
        add(bottom(), BorderLayout.SOUTH);
        logout.setFocusable(false);
        logout.setBorderPainted(false);
        logout.setBackground(Theme.SOFT);
        logout.setForeground(Theme.MUTED);
        logout.addActionListener(event -> exit.run());
        refresh();
    }

    public void addItem(String name, Icon icon, Runnable select) {
        JButton item = item(icon);
        int index = items.size();
        item.addActionListener(event -> select(index, select));
        items.add(item);
        names.add(name);
        itemColumn.add(item);
        itemColumn.add(Box.createVerticalStrut(6));
        refresh();
    }

    public void showUser(String name) {
        user.setText(name);
        avatar.show(name);
    }

    public void selectFirst() {
        items.getFirst().doClick();
    }

    private void select(int index, Runnable select) {
        selected = index;
        select.run();
        refresh();
    }

    private JPanel top() {
        JPanel top = column();
        JPanel head = new JPanel(new BorderLayout(8, 0));
        head.setAlignmentX(LEFT_ALIGNMENT);
        JButton toggle = item(Icons.bars());
        toggle.addActionListener(event -> toggle());
        head.add(toggle, BorderLayout.WEST);
        title.setHorizontalAlignment(SwingConstants.LEFT);
        head.add(title, BorderLayout.CENTER);
        top.add(head);
        top.add(Box.createVerticalStrut(26));
        itemColumn.setAlignmentX(LEFT_ALIGNMENT);
        top.add(itemColumn);
        return top;
    }

    private JPanel bottom() {
        JPanel bottom = column();
        JPanel person = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        person.setAlignmentX(LEFT_ALIGNMENT);
        person.add(avatar);
        person.add(user);
        bottom.add(person);
        bottom.add(Box.createVerticalStrut(12));
        logout.setAlignmentX(LEFT_ALIGNMENT);
        bottom.add(logout);
        return bottom;
    }

    private void toggle() {
        open = !open;
        refresh();
    }

    private void refresh() {
        setPreferredSize(new Dimension(widthOf(), 0));
        title.setVisible(open);
        user.setVisible(open);
        for (int i = 0; i < items.size(); i++) {
            paint(items.get(i), i);
        }
        logout.setText(textOf("Cerrar sesión"));
        logout.setIcon(Icons.exit());
        logout.setMaximumSize(new Dimension(widthOf() - 24, 40));
        revalidate();
        repaint();
    }

    private void paint(JButton item, int index) {
        item.setText(textOf(names.get(index)));
        item.setHorizontalAlignment(alignment());
        item.setMaximumSize(new Dimension(widthOf() - 24, 44));
        item.setContentAreaFilled(index == selected);
        item.setForeground(colorOf(index));
    }

    private Color colorOf(int index) {
        if (index == selected) {
            return Color.WHITE;
        }
        return Theme.TEXT;
    }

    private String textOf(String text) {
        if (open) {
            return text;
        }
        return "";
    }

    private int alignment() {
        if (open) {
            return SwingConstants.LEFT;
        }
        return SwingConstants.CENTER;
    }

    private int widthOf() {
        if (open) {
            return OPEN_WIDTH;
        }
        return CLOSED_WIDTH;
    }

    private static JButton item(Icon icon) {
        JButton item = new JButton(icon);
        item.setBackground(Theme.ACCENT);
        item.setForeground(Theme.TEXT);
        item.setContentAreaFilled(false);
        item.setBorderPainted(false);
        item.setFocusable(false);
        item.setIconTextGap(14);
        item.setFont(item.getFont().deriveFont(Font.BOLD, 15f));
        item.setAlignmentX(LEFT_ALIGNMENT);
        item.setMargin(new Insets(10, 14, 10, 14));
        return item;
    }

    private static JPanel column() {
        JPanel column = new JPanel();
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));
        return column;
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(new Color(255, 255, 255, 140));
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(Theme.LINE);
        g.fillRect(getWidth() - 1, 0, 1, getHeight());
    }
}
