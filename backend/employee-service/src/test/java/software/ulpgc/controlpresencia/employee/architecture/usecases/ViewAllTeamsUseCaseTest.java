package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.FileTeamStore;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllTeamsUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void should_return_every_stored_team() {
        FileTeamStore store = new FileTeamStore(folder);
        store.save(new Team("t1", "Cocina", Set.of("e1")));
        assertEquals(List.of(new Team("t1", "Cocina", Set.of("e1"))), new ViewAllTeamsUseCase(store).execute());
    }

    @Test
    void should_return_an_empty_list_when_there_are_no_teams() {
        assertEquals(List.of(), new ViewAllTeamsUseCase(new FileTeamStore(folder)).execute());
    }
}
