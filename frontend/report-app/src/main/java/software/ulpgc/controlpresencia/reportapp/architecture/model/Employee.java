package software.ulpgc.controlpresencia.reportapp.architecture.model;

public record Employee(String id, String name) {
    public static final Employee EVERYONE = new Employee("", "Todos");

    @Override
    public String toString() {
        return name;
    }
}
