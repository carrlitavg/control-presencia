package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileTeamStore implements TeamStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileTeamStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(Team team) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(team.id()), gson.toJson(team));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Team load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new TeamNotFoundException("Team not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public List<Team> loadAll() {
        if (!Files.exists(folder)) {
            return List.of();
        }
        return files().stream().map(this::read).toList();
    }

    private List<Path> files() {
        try (Stream<Path> files = Files.list(folder)) {
            return files.toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Team read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Team.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
