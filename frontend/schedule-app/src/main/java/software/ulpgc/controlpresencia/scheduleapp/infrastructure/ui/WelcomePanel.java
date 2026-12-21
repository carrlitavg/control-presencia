package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.uikit.Icons;
import software.ulpgc.controlpresencia.uikit.Logo;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends RoundPanel {
    public WelcomePanel(Runnable enter) {
        setPreferredSize(new Dimension(420, 320));
        add(new Logo(84, Icons.people()));
        add(Box.createVerticalStrut(18));
        add(Theme.title("Recursos humanos"));
        add(Box.createVerticalStrut(6));
        add(Theme.subtitle("Plantilla, horarios y asignaciones"));
        add(Box.createVerticalStrut(34));
        add(Theme.button("Entrar", Theme.ACCENT, enter));
    }
}
