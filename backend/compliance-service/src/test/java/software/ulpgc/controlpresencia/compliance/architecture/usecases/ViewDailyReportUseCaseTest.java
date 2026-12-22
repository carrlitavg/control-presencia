package software.ulpgc.controlpresencia.compliance.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.compliance.architecture.domain.*;
import software.ulpgc.controlpresencia.compliance.architecture.model.Clocking;
import software.ulpgc.controlpresencia.compliance.architecture.model.ClockingType;
import software.ulpgc.controlpresencia.compliance.architecture.model.DailyReport;
import software.ulpgc.controlpresencia.compliance.architecture.model.Incident;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewDailyReportUseCaseTest {
    private static final ZoneId MADRID = ZoneId.of("Europe/Madrid");
    private static final LocalDate MONDAY = LocalDate.of(2026, 12, 14);
    private static final Clock NEXT_YEAR = Clock.fixed(Instant.parse("2027-01-01T00:00:00Z"), ZoneOffset.UTC);
    private static final List<IncidentRule> RULES = List.of(
            new AbsentRule(), new LateRule(Duration.ofMinutes(3)), new EarlyLeaveRule(), new PendingClockOutRule());

    @Test
    void a_correct_day_should_have_no_incidents_and_a_zero_balance() {
        DailyReport report = office(List.of(new Clocking(ClockingType.In, at(MONDAY, 8, 0)), new Clocking(ClockingType.Out, at(MONDAY, 15, 0))))
                .execute("e1", MONDAY, MADRID);
        assertEquals(List.of(), report.incidents());
        assertEquals(Duration.ofHours(7), report.worked());
        assertEquals(Duration.ZERO, report.balance());
    }

    @Test
    void clocking_in_ten_minutes_late_should_be_late_with_ten_minutes_less() {
        DailyReport report = office(List.of(new Clocking(ClockingType.In, at(MONDAY, 8, 10)), new Clocking(ClockingType.Out, at(MONDAY, 15, 0))))
                .execute("e1", MONDAY, MADRID);
        assertEquals(List.of(Incident.Late), report.incidents());
        assertEquals(Duration.ofMinutes(-10), report.balance());
    }

    @Test
    void no_clockings_should_be_absent() {
        DailyReport report = office(List.of()).execute("e1", MONDAY, MADRID);
        assertEquals(List.of(Incident.Absent), report.incidents());
        assertEquals(Duration.ofHours(-7), report.balance());
    }

    @Test
    void someone_who_is_working_should_be_clocked_in() {
        assertTrue(office(List.of(new Clocking(ClockingType.In, at(MONDAY, 8, 0)))).execute("e1", MONDAY, MADRID).clockedIn());
    }

    @Test
    void someone_without_schedule_should_throw_schedule_not_assigned() {
        assertThrows(ScheduleNotAssignedException.class, () -> office(List.of()).execute("nobody", MONDAY, MADRID));
    }

    @Test
    void the_night_the_clocks_go_back_should_be_correct_with_one_hour_of_time_change() {
        LocalDate saturday = LocalDate.of(2026, 10, 24);
        List<Clocking> history = List.of(new Clocking(ClockingType.In, at(saturday, 22, 0)), new Clocking(ClockingType.Out, at(saturday.plusDays(1), 6, 0)));
        DailyReport report = useCase(history, new FakeScheduleClient("22:00", "06:00")).execute("e1", saturday, MADRID);
        assertEquals(List.of(), report.incidents());
        assertEquals(Duration.ofHours(9), report.worked());
        assertEquals(Duration.ZERO, report.balance());
        assertEquals(Duration.ofHours(1), report.timeChange());
    }

    private static ViewDailyReportUseCase office(List<Clocking> history) {
        return useCase(history, new FakeScheduleClient("08:00", "15:00"));
    }

    private static ViewDailyReportUseCase useCase(List<Clocking> history, FakeScheduleClient scheduleClient) {
        return new ViewDailyReportUseCase(new FakeClockingClient(history), new FakeAssignmentClient(Set.of("e1")), scheduleClient, RULES, NEXT_YEAR);
    }

    private static ZonedDateTime at(LocalDate date, int hour, int minute) {
        return date.atTime(hour, minute).atZone(MADRID);
    }
}
