package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class AppWindow extends JFrame {
    private final CardLayout screens = new CardLayout();
    private final JPanel root = Theme.panel(screens);
    private final CardLayout sections = new CardLayout();
    private final JPanel content = Theme.panel(sections);
    private final SideMenu menu = new SideMenu(this::confirmExit);

    public AppWindow(String title) {
        setTitle(title);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new Background());
        JPanel main = Theme.panel(new BorderLayout());
        main.add(menu, BorderLayout.WEST);
        content.setBorder(BorderFactory.createEmptyBorder(28, 34, 28, 34));
        main.add(content, BorderLayout.CENTER);
        root.add(main, "main");
        add(root);
        setMinimumSize(new Dimension(1080, 640));
        setSize(1180, 740);
        setLocationRelativeTo(null);
    }

    public void welcome(JComponent welcome) {
        root.add(centered(welcome), "welcome");
        screens.show(root, "welcome");
    }

    public void addSection(String name, Icon icon, Section section) {
        content.add(section.view(), name);
        menu.addItem(name, icon, () -> show(name, section));
    }

    public void enter(String user) {
        menu.showUser(user);
        screens.show(root, "main");
        menu.selectFirst();
    }

    private void confirmExit() {
        if (Theme.confirm(this, "¿Seguro que quieres cerrar sesión?")) {
            screens.show(root, "welcome");
        }
    }

    public static JPanel centered(JComponent component) {
        JPanel panel = Theme.panel(new GridBagLayout());
        panel.add(component);
        return panel;
    }

    private void show(String name, Section section) {
        section.refresh();
        sections.show(content, name);
    }
}
