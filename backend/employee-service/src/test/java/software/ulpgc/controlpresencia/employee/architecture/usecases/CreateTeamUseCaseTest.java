package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CreateTeamUseCaseTest {
    @Test
    void should_save_an_empty_team_with_the_returned_id() {
        FakeTeamStore store = new FakeTeamStore();
        String id = new CreateTeamUseCase(store).execute("Cocina");
        assertEquals(new Team(id, "Cocina", Set.of()), store.load(id));
    }
}
