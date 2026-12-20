package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

public record Schedule(String id, String name) {
    @Override
    public String toString() {
        return name;
    }
}
