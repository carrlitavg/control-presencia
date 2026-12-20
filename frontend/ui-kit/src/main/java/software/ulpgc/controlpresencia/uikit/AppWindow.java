package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class AppWindow extends JFrame {
    private final CardLayout screens = new CardLayout();
    private final JPanel root = new JPanel(screens);
    private final CardLayout sections = new CardLayout();
    private final JPanel content = new JPanel(sections);
    private final TopBar bar;

    public AppWindow(String title) {
        setTitle(title);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        bar = new TopBar(title, this::exit);
        JPanel main = new JPanel(new BorderLayout());
        main.add(bar, BorderLayout.NORTH);
        content.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        main.add(content, BorderLayout.CENTER);
        root.add(main, "main");
        add(root);
        setSize(1000, 640);
        setLocationRelativeTo(null);
    }

    public void welcome(JComponent welcome) {
        root.add(centered(welcome), "welcome");
        screens.show(root, "welcome");
    }

    public void addSection(String name, Section section) {
        content.add(section.view(), name);
        bar.addTab(name, selected -> show(selected, section));
    }

    public void enter(String user) {
        bar.showUser(user);
        screens.show(root, "main");
        bar.selectFirst();
    }

    public void exit() {
        screens.show(root, "welcome");
    }

    public static JPanel centered(JComponent component) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.add(component);
        return panel;
    }

    private void show(String name, Section section) {
        section.refresh();
        sections.show(content, name);
    }
}
