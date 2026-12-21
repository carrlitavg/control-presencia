package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.awt.*;

public class EmptyHintRenderer extends DefaultListCellRenderer {
    private final String hint;

    public EmptyHintRenderer(String hint) {
        this.hint = hint;
    }

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean selected, boolean focused) {
        super.getListCellRendererComponent(list, value, index, selected, focused);
        if (value == null) {
            setText(hint);
            setForeground(Theme.MUTED);
        }
        return this;
    }
}
