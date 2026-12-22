package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class BackgroundTask<T> extends SwingWorker<T, Void> {
    private final Supplier<T> source;
    private final Consumer<T> show;
    private final Consumer<String> fail;

    public BackgroundTask(Supplier<T> source, Consumer<T> show, Consumer<String> fail) {
        this.source = source;
        this.show = show;
        this.fail = fail;
    }

    @Override
    protected T doInBackground() {
        return source.get();
    }

    @Override
    protected void done() {
        try {
            show.accept(get());
        } catch (ExecutionException e) {
            fail.accept(e.getCause().getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
