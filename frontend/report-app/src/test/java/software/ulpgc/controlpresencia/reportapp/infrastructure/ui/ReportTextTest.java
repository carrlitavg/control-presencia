package software.ulpgc.controlpresencia.reportapp.infrastructure.ui;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.reportapp.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.reportapp.architecture.model.Incident;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReportTextTest {
    @Test
    void should_say_who_is_working_now() {
        assertEquals("Presente", ReportText.presenceOf(report(true, List.of())));
        assertEquals("Fuera", ReportText.presenceOf(report(false, List.of())));
    }

    @Test
    void should_write_the_incidents_in_spanish() {
        assertEquals("Sin incidencias", ReportText.incidentsOf(report(false, List.of())));
        assertEquals("Retraso, Salida temprana", ReportText.incidentsOf(report(false, List.of(Incident.Late, Incident.EarlyLeave))));
    }

    @Test
    void should_explain_the_balance() {
        assertEquals("Al día", ReportText.balanceOf(Duration.ZERO));
        assertEquals("Le faltan 1 h 30 min", ReportText.balanceOf(Duration.ofMinutes(-90)));
        assertEquals("Horas extra: 0 h 15 min", ReportText.balanceOf(Duration.ofMinutes(15)));
    }

    private DailyReport report(boolean clockedIn, List<Incident> incidents) {
        return new DailyReport("e1", LocalDate.of(2026, 12, 14), clockedIn, incidents, Duration.ZERO, Duration.ZERO, Duration.ZERO);
    }
}
