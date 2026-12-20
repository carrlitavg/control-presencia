package software.ulpgc.controlpresencia.clockingapp.architecture.model;

public record Employee(String id, String name) {
    @Override
    public String toString() {
        return name;
    }
}
