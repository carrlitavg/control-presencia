package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteTeamStore;

import java.nio.file.Path;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewTeamUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_the_stored_team() {
        SqliteTeamStore store = new SqliteTeamStore(folder.resolve("test.db"));
        store.save(new Team("t1", "Cocina", Set.of("e1")));
        assertEquals(new Team("t1", "Cocina", Set.of("e1")), new ViewTeamUseCase(store).execute("t1"));
    }

    @Test
    void should_fail_when_the_team_does_not_exist() {
        assertThrows(TeamNotFoundException.class, () -> new ViewTeamUseCase(new SqliteTeamStore(folder.resolve("test.db"))).execute("nope"));
    }
}
