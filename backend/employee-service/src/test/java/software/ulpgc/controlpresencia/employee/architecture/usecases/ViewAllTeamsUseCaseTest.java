package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewAllTeamsUseCaseTest {
    @Test
    void should_return_every_stored_team() {
        FakeTeamStore store = new FakeTeamStore();
        store.save(new Team("t1", "Cocina", Set.of("e1")));
        assertEquals(List.of(new Team("t1", "Cocina", Set.of("e1"))), new ViewAllTeamsUseCase(store).execute());
    }

    @Test
    void should_order_them_by_name() {
        FakeTeamStore store = new FakeTeamStore();
        store.save(new Team("t2", "Sala", Set.of()));
        store.save(new Team("t1", "Cocina", Set.of()));
        assertEquals(List.of(new Team("t1", "Cocina", Set.of()), new Team("t2", "Sala", Set.of())), new ViewAllTeamsUseCase(store).execute());
    }

    @Test
    void should_return_an_empty_list_when_there_are_no_teams() {
        assertEquals(List.of(), new ViewAllTeamsUseCase(new FakeTeamStore()).execute());
    }
}
