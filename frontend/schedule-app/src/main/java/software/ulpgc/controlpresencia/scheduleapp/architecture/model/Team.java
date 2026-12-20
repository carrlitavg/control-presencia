package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

import java.util.List;

public record Team(String id, String name, List<String> members) implements Assignee {
    @Override
    public String toString() {
        return name;
    }
}
