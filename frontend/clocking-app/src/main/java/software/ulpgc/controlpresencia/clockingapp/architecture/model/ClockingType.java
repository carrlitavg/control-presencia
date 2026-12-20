package software.ulpgc.controlpresencia.clockingapp.architecture.model;

public enum ClockingType {
    In("Entrada"),
    Out("Salida");

    private final String label;

    ClockingType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
