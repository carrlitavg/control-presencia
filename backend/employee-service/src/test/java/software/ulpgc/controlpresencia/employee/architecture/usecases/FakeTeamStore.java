package software.ulpgc.controlpresencia.employee.architecture.usecases;

import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FakeTeamStore implements TeamStore {
    private final Map<String, Team> teams = new LinkedHashMap<>();

    @Override
    public void save(Team team) {
        teams.put(team.id(), team);
    }

    @Override
    public Team load(String id) {
        if (!teams.containsKey(id)) {
            throw new TeamNotFoundException("Team not found: " + id);
        }
        return teams.get(id);
    }

    @Override
    public List<Team> loadAll() {
        return new ArrayList<>(teams.values());
    }
}
