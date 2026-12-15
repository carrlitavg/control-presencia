package software.ulpgc.controlpresencia.employee.architecture.ports;

import software.ulpgc.controlpresencia.employee.architecture.model.Team;

import java.util.List;

public interface TeamStore {
    void save(Team team);
    Team load(String id);
    List<Team> loadAll();
}
