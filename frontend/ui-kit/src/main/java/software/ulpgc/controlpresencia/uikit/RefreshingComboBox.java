package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import java.util.List;
import java.util.Vector;
import java.util.function.Supplier;

public class RefreshingComboBox<T> extends JComboBox<T> {
    private final Supplier<List<T>> source;

    public RefreshingComboBox(Supplier<List<T>> source, String empty) {
        this.source = source;
        Theme.rounded(this);
        setRenderer(new EmptyHintRenderer(empty));
        addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                reload();
            }

            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
            }

            public void popupMenuCanceled(PopupMenuEvent e) {
            }
        });
    }

    public void reload() {
        Object selected = getSelectedItem();
        List<T> items = source.get();
        setModel(new DefaultComboBoxModel<>(new Vector<>(items)));
        if (selected != null && items.contains(selected)) {
            setSelectedItem(selected);
        }
    }

    public T selected() {
        return getItemAt(getSelectedIndex());
    }
}
