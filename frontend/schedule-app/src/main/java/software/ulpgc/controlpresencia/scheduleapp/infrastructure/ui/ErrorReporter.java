package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;
import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.uikit.Theme;

import java.awt.*;
import java.time.DateTimeException;
import java.util.List;
import java.util.function.Supplier;

public class ErrorReporter {
    public static void run(Component parent, Runnable action) {
        try {
            action.run();
        } catch (RequestFailedException | InvalidScheduleException | DateTimeException e) {
            Theme.error(parent, e.getMessage());
        }
    }

    public static <T> List<T> listOrNone(Component parent, Supplier<List<T>> source) {
        try {
            return source.get();
        } catch (RequestFailedException e) {
            Theme.error(parent, e.getMessage());
            return List.of();
        }
    }
}
