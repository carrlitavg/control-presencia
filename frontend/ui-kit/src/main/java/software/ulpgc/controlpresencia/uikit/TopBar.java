package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class TopBar extends JPanel {
    private final ButtonGroup group = new ButtonGroup();
    private final JPanel tabs = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
    private final JLabel user = Theme.label("", 14f, Font.BOLD, Theme.TEXT);

    public TopBar(String title, Runnable exit) {
        super(new BorderLayout());
        setBackground(Theme.CARD);
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.LINE), BorderFactory.createEmptyBorder(10, 18, 10, 18)));
        tabs.setOpaque(false);
        add(Theme.label(title, 16f, Font.BOLD, Theme.ACCENT), BorderLayout.WEST);
        JPanel middle = new JPanel(new GridBagLayout());
        middle.setOpaque(false);
        middle.add(tabs);
        add(middle, BorderLayout.CENTER);
        add(userSide(exit), BorderLayout.EAST);
    }

    public void addTab(String name, Consumer<String> select) {
        JToggleButton tab = new JToggleButton(name);
        tab.putClientProperty("JButton.buttonType", "roundRect");
        tab.setMargin(new Insets(6, 18, 6, 18));
        tab.setFocusable(false);
        tab.addActionListener(e -> select.accept(name));
        group.add(tab);
        tabs.add(tab);
        if (group.getButtonCount() == 1) {
            tab.setSelected(true);
        }
    }

    public void selectFirst() {
        group.getElements().nextElement().doClick();
    }

    public void showUser(String name) {
        user.setText(name);
    }

    private JPanel userSide(Runnable exit) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.add(user);
        JButton button = new JButton("Cerrar sesión");
        button.putClientProperty("JButton.buttonType", "borderless");
        button.setForeground(Theme.MUTED);
        button.setFocusable(false);
        button.addActionListener(e -> exit.run());
        panel.add(button);
        return panel;
    }
}
