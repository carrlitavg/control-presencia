package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileEmployeeStore implements EmployeeStore {
    private final Path folder;
    private final Gson gson = new Gson();

    public FileEmployeeStore(Path folder) {
        this.folder = folder;
    }

    @Override
    public void save(Employee employee) {
        try {
            Files.createDirectories(folder);
            Files.writeString(fileOf(employee.id()), gson.toJson(employee));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Employee load(String id) {
        if (!Files.exists(fileOf(id))) {
            throw new EmployeeNotFoundException("Employee not found: " + id);
        }
        return read(fileOf(id));
    }

    @Override
    public List<Employee> loadAll() {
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

    private Employee read(Path file) {
        try {
            return gson.fromJson(Files.readString(file), Employee.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path fileOf(String id) {
        return folder.resolve(id + ".json");
    }
}
