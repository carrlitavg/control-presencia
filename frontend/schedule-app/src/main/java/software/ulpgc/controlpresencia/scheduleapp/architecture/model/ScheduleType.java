package software.ulpgc.controlpresencia.scheduleapp.architecture.model;

public enum ScheduleType {
    Continuous("Corrido"),
    Split("Partido"),
    Shift("Turnos");

    private final String label;

    ScheduleType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
