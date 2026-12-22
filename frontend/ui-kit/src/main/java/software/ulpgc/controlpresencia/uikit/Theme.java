package software.ulpgc.controlpresencia.uikit;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;

public class Theme {
    public static final Color BACKGROUND = new Color(243, 245, 249);
    public static final Color CARD = Color.WHITE;
    public static final Color ACCENT = new Color(107, 155, 242);
    public static final Color LAVENDER = new Color(142, 124, 240);
    public static final Color GREEN = new Color(46, 160, 100);
    public static final Color ORANGE = new Color(230, 160, 70);
    public static final Color RED = new Color(220, 70, 70);
    public static final Color MUTED = new Color(110, 116, 128);
    public static final Color TEXT = new Color(33, 37, 41);
    public static final Color SOFT = new Color(238, 240, 246);
    public static final Color LINE = new Color(224, 228, 235);

    public static void setup() {
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 999);
        UIManager.put("Component.arc", 999);
        UIManager.put("TextComponent.arc", 999);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ToggleButton.selectedBackground", ACCENT);
        UIManager.put("ToggleButton.selectedForeground", Color.WHITE);
        UIManager.put("List.selectionBackground", ACCENT);
        UIManager.put("ComboBox.selectionBackground", ACCENT);
        UIManager.put("Table.selectionBackground", ACCENT);
        UIManager.put("Component.focusColor", ACCENT);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.rowHeight", 30);
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("defaultFont", new Font("SansSerif", Font.PLAIN, 14));
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
    }

    public static boolean confirm(Component parent, String question) {
        return JOptionPane.showConfirmDialog(parent, question, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Algo ha fallado", JOptionPane.ERROR_MESSAGE);
    }

    public static JPanel panel(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }

    public static JPanel column() {
        JPanel column = panel(new FlowLayout());
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));
        return column;
    }

    public static JScrollPane scroll(JComponent view) {
        JScrollPane scroll = new JScrollPane(view);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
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

    public static JLabel left(JLabel label) {
        label.setHorizontalAlignment(SwingConstants.LEFT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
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

    public static JTextField field(String hint) {
        JTextField field = new JTextField();
        field.putClientProperty("JTextField.placeholderText", hint);
        field.setPreferredSize(new Dimension(280, 36));
        field.setMaximumSize(new Dimension(320, 36));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        return field;
    }

    public static JComboBox<?> rounded(JComboBox<?> box) {
        box.setMaximumSize(new Dimension(320, 36));
        box.setPreferredSize(new Dimension(280, 36));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        return box;
    }

    public static void small(JSpinner spinner) {
        spinner.setPreferredSize(new Dimension(130, 36));
        spinner.setMaximumSize(new Dimension(150, 36));
        spinner.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}
