package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.domain.WorkingDayRule;
import software.ulpgc.controlpresencia.schedule.architecture.model.Schedule;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;

public class FileScheduleStore implements ScheduleStore {
    private final Path folder;
    private final Gson gson = gson();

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

    private static Gson gson() {
        return new GsonBuilder()
                .registerTypeAdapter(LocalTime.class, new LocalTimeConverter())
                .registerTypeAdapter(LocalDate.class, new LocalDateConverter())
                .registerTypeAdapter(Schedule.class, new InterfaceConverter<Schedule>())
                .registerTypeAdapter(WorkingDayRule.class, new InterfaceConverter<WorkingDayRule>())
                .create();
    }
}
