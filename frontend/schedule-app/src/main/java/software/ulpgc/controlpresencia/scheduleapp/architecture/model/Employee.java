package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

public record Employee(String id, String name) implements Assignee {
    @Override
    public String toString() {
        return name;
    }
}
