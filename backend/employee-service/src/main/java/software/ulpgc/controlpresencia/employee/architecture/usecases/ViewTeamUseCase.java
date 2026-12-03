package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

public class ViewTeamUseCase {
    private final TeamStore store;

    public ViewTeamUseCase(TeamStore store) {
        this.store = store;
    }

    public Team execute(String id) {
        return store.load(id);
    }
}
