package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.util.List;

public class ViewAllTeamsUseCase {
    private final TeamStore store;

    public ViewAllTeamsUseCase(TeamStore store) {
        this.store = store;
    }

    public List<Team> execute() {
        return store.loadAll();
    }
}
