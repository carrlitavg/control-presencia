package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class FileTeamStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_a_saved_team_with_its_members() {
        FileTeamStore store = new FileTeamStore(folder);
        store.save(new Team("t1", "Cocina", Set.of("e1", "e2")));
        assertEquals(new Team("t1", "Cocina", Set.of("e1", "e2")), store.load("t1"));
    }

    @Test
    void should_load_all_saved_teams() {
        FileTeamStore store = new FileTeamStore(folder);
        store.save(new Team("t1", "Cocina", Set.of()));
        store.save(new Team("t2", "Sala", Set.of()));
        assertEquals(2, store.loadAll().size());
    }

    @Test
    void should_load_no_teams_when_nothing_was_saved() {
        assertEquals(List.of(), new FileTeamStore(folder.resolve("empty")).loadAll());
    }

    @Test
    void should_fail_when_the_team_does_not_exist() {
        assertThrows(TeamNotFoundException.class, () -> new FileTeamStore(folder).load("nobody"));
    }
}
