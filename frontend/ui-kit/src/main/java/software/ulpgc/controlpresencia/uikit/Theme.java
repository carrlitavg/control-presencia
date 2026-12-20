package software.ulpgc.controlpresencia.uikit;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;

public class Theme {
    public static final Color BACKGROUND = new Color(243, 245, 249);
    public static final Color CARD = Color.WHITE;
    public static final Color ACCENT = new Color(52, 103, 235);
    public static final Color GREEN = new Color(46, 160, 100);
    public static final Color ORANGE = new Color(230, 160, 70);
    public static final Color RED = new Color(220, 70, 70);
    public static final Color MUTED = new Color(110, 116, 128);
    public static final Color TEXT = new Color(33, 37, 41);
    public static final Color LINE = new Color(224, 228, 235);

    public static void setup() {
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 999);
        UIManager.put("Component.arc", 999);
        UIManager.put("TextComponent.arc", 999);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ToggleButton.selectedBackground", ACCENT);
        UIManager.put("ToggleButton.selectedForeground", Color.WHITE);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.rowHeight", 30);
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("defaultFont", new Font("SansSerif", Font.PLAIN, 14));
    }

    public static JLabel title(String text) {
        return label(text, 26f, Font.BOLD, TEXT);
    }

    public static JLabel subtitle(String text) {
        return label(text, 14f, Font.PLAIN, MUTED);
    }

    public static JLabel label(String text, float size, int style, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(style, size));
        label.setForeground(color);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    public static JButton button(String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        button.setMargin(new Insets(8, 22, 8, 22));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(e -> action.run());
        return button;
    }

    public static JTextField field(String hint, int columns) {
        JTextField field = new JTextField(columns);
        field.putClientProperty("JTextField.placeholderText", hint);
        field.setPreferredSize(new Dimension(200, 36));
        field.setMaximumSize(new Dimension(320, 36));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        return field;
    }

    public static JPanel columns(JComponent form, JComponent list) {
        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(1, 2, 18, 0));
        panel.add(top);
        panel.add(list);
        return panel;
    }

    public static JComboBox<?> rounded(JComboBox<?> box) {
        box.setMaximumSize(new Dimension(320, 36));
        box.setPreferredSize(new Dimension(200, 36));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        return box;
    }
}
