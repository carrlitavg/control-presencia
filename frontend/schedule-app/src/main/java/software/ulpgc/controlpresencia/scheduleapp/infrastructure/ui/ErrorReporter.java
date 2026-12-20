package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;
import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.RequestFailedException;

import javax.swing.*;
import java.awt.*;
import java.time.DateTimeException;

public class ErrorReporter {
    public static void run(Component parent, Runnable action) {
        try {
            action.run();
        } catch (RequestFailedException | InvalidScheduleException | DateTimeException e) {
            JOptionPane.showMessageDialog(parent, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
