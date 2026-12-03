package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.util.Set;
import java.util.UUID;

public class CreateTeamUseCase {
    private final TeamStore store;

    public CreateTeamUseCase(TeamStore store) {
        this.store = store;
    }

    public String execute(String name) {
        Team team = new Team(UUID.randomUUID().toString(), name, Set.of());
        store.save(team);
        return team.id();
    }
}
