package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public class FileScheduleAssignmentStore implements ScheduleAssignmentStore {
    private final Path folder;
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
            .create();

    public FileScheduleAssignmentStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(ScheduleAssignment assignment) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(assignment.id()), gson.toJson(assignment));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public ScheduleAssignment load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new ScheduleAssignmentNotFoundException("Schedule assignment not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public List<ScheduleAssignment> loadAll() {
        if (!Files.exists(folder)) {
            return List.of();
        }
        return files().stream().map(this::read).toList();
    }

    @Override
    public void delete(String id) {
        try {
            Files.deleteIfExists(fileOf(id));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private List<Path> files() {
        try (Stream<Path> files = Files.list(folder)) {
            return files.toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private ScheduleAssignment read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), ScheduleAssignment.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
