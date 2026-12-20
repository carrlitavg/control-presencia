package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

public enum AssigneeType {
    Employee("Empleado"),
    Team("Equipo");

    private final String label;

    AssigneeType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
