package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.uikit.Theme;

import java.awt.*;

public class ClockingColor {
    public static Color of(Clocking clocking) {
        if (clocking.type() == ClockingType.In) {
            return Theme.GREEN;
        }
        return Theme.RED;
    }
}
