package software.ulpgc.controlpresencia.reportapp.architecture.model;

public enum Incident {
    Late("Retraso"),
    EarlyLeave("Salida temprana"),
    Absent("Ausencia"),
    PendingClockOut("Salida sin fichar");

    private final String label;

    Incident(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
