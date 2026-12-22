package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class ViewSwitcher extends JPanel {
    private final CardLayout views = new CardLayout();
    private final JPanel content = Theme.panel(views);
    private final ButtonGroup group = new ButtonGroup();
    private final JPanel tabs = Theme.panel(new FlowLayout(FlowLayout.CENTER, 8, 0));

    public ViewSwitcher(String listName, JComponent list, String formName, JComponent form) {
        super(new BorderLayout(0, 20));
        setOpaque(false);
        add(tabs, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        addView(listName, list);
        addView(formName, centered(form));
        group.getElements().nextElement().setSelected(true);
    }

    private void addView(String name, JComponent view) {
        JToggleButton tab = new JToggleButton(name);
        tab.putClientProperty("JButton.buttonType", "roundRect");
        tab.setMargin(new Insets(8, 22, 8, 22));
        tab.setFont(tab.getFont().deriveFont(Font.BOLD, 14f));
        tab.setFocusable(false);
        tab.addActionListener(event -> views.show(content, name));
        group.add(tab);
        tabs.add(tab);
        content.add(view, name);
    }

    private static JScrollPane centered(JComponent form) {
        form.add(Box.createRigidArea(new Dimension(440, 30)));
        return Theme.scroll(AppWindow.centered(form));
    }
}
