package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileScheduleStore implements ScheduleStore {
    private final Path folder;
    private final Gson gson = ScheduleGson.create();

    public FileScheduleStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(String id, ScheduleCalendar calendar) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(id), gson.toJson(calendar));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public ScheduleCalendar load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new ScheduleNotFoundException("Schedule not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public Map<String, ScheduleCalendar> loadAll() {
        if (!Files.exists(folder)) {
            return Map.of();
        }
        return files().stream().collect(Collectors.toMap(this::idOf, this::read));
    }

    private List<Path> files() {
        try (Stream<Path> files = Files.list(folder)) {
            return files.toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String idOf(Path file) {
        return file.getFileName().toString().replace(".json", "");
    }

    private ScheduleCalendar read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), ScheduleCalendar.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
