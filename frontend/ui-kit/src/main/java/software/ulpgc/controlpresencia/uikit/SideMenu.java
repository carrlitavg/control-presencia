package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SideMenu extends JPanel {
    private static final Color VEIL = new Color(255, 255, 255, 140);
    private static final int OPEN_WIDTH = 240;
    private static final int CLOSED_WIDTH = 76;
    private final List<MenuButton> items = new ArrayList<>();
    private final JPanel itemColumn = Theme.column();
    private final JLabel title = Theme.label("Control de presencia", 14f, Font.BOLD, Theme.TEXT);
    private final Avatar avatar = new Avatar(40);
    private final JLabel user = Theme.label(" ", 14f, Font.BOLD, Theme.TEXT);
    private final MenuButton logout = new MenuButton("Cerrar sesión", Icons.exit());
    private boolean isOpen = true;

    public SideMenu(Runnable exit) {
        super(new BorderLayout());
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(16, 12, 18, 12));
        setPreferredSize(new Dimension(OPEN_WIDTH, 0));
        itemColumn.setAlignmentX(LEFT_ALIGNMENT);
        add(top(), BorderLayout.NORTH);
        add(bottom(), BorderLayout.SOUTH);
        logout.setBackground(Theme.SOFT);
        logout.setForeground(Theme.MUTED);
        logout.setContentAreaFilled(true);
        logout.addActionListener(event -> exit.run());
    }

    public void addItem(String name, Icon icon, Runnable show) {
        MenuButton item = new MenuButton(name, icon);
        item.addActionListener(event -> select(item, show));
        items.add(item);
        itemColumn.add(item);
        itemColumn.add(Box.createVerticalStrut(6));
    }

    public void showUser(String name) {
        user.setText(name);
        avatar.show(name);
    }

    public void selectFirst() {
        items.getFirst().doClick();
    }

    private void select(MenuButton selected, Runnable show) {
        items.forEach(item -> item.select(item == selected));
        show.run();
    }

    private void toggle() {
        if (isOpen) {
            close();
            return;
        }
        open();
    }

    private void open() {
        resize(true, OPEN_WIDTH);
        items.forEach(MenuButton::open);
        logout.open();
    }

    private void close() {
        resize(false, CLOSED_WIDTH);
        items.forEach(MenuButton::close);
        logout.close();
    }

    private void resize(boolean open, int width) {
        isOpen = open;
        title.setVisible(open);
        user.setVisible(open);
        setPreferredSize(new Dimension(width, 0));
        revalidate();
    }

    private JPanel top() {
        JPanel top = Theme.column();
        top.add(head());
        top.add(Box.createVerticalStrut(26));
        top.add(itemColumn);
        return top;
    }

    private JPanel head() {
        JPanel head = Theme.panel(new BorderLayout(8, 0));
        head.setAlignmentX(LEFT_ALIGNMENT);
        MenuButton toggle = new MenuButton("", Icons.bars());
        toggle.addActionListener(event -> toggle());
        title.setHorizontalAlignment(SwingConstants.LEFT);
        head.add(toggle, BorderLayout.WEST);
        head.add(title, BorderLayout.CENTER);
        return head;
    }

    private JPanel bottom() {
        JPanel bottom = Theme.column();
        bottom.add(person());
        bottom.add(Box.createVerticalStrut(12));
        bottom.add(logout);
        return bottom;
    }

    private JPanel person() {
        JPanel person = Theme.panel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        person.setAlignmentX(LEFT_ALIGNMENT);
        person.add(avatar);
        person.add(user);
        return person;
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(VEIL);
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(Theme.LINE);
        g.fillRect(getWidth() - 1, 0, 1, getHeight());
    }
}
