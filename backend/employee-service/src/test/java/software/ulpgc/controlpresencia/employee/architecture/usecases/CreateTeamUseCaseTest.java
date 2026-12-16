package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteTeamStore;

import java.nio.file.Path;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CreateTeamUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_save_an_empty_team_with_the_returned_id() {
        SqliteTeamStore store = new SqliteTeamStore(folder.resolve("test.db"));
        String id = new CreateTeamUseCase(store).execute("Cocina");
        assertEquals(new Team(id, "Cocina", Set.of()), store.load(id));
    }
}
