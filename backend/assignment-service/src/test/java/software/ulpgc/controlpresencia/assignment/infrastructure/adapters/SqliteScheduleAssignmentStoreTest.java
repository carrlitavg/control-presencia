package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteScheduleAssignmentStoreTest {
    private static final ScheduleAssignment ANA = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
    private static final ScheduleAssignment KITCHEN = new ScheduleAssignment("a2", "s2", "t1", AssigneeType.Team, LocalDate.of(2027, 3, 15), LocalDate.of(2027, 6, 30));

    @TempDir
    Path folder;

    @Test
    void should_load_the_same_assignment_that_was_saved() {
        SqliteScheduleAssignmentStore store = new SqliteScheduleAssignmentStore(folder.resolve("test.db"));
        store.save(ANA);
        assertEquals(ANA, store.load("a1"));
    }

    @Test
    void should_fail_when_the_assignment_does_not_exist() {
        SqliteScheduleAssignmentStore store = new SqliteScheduleAssignmentStore(folder.resolve("test.db"));
        assertThrows(ScheduleAssignmentNotFoundException.class, () -> store.load("a1"));
    }

    @Test
    void should_load_all_the_saved_assignments() {
        SqliteScheduleAssignmentStore store = new SqliteScheduleAssignmentStore(folder.resolve("test.db"));
        store.save(ANA);
        store.save(KITCHEN);
        assertEquals(2, store.loadAll().size());
        assertTrue(store.loadAll().containsAll(List.of(ANA, KITCHEN)));
    }

    @Test
    void should_load_nothing_when_the_table_is_empty() {
        assertEquals(List.of(), new SqliteScheduleAssignmentStore(folder.resolve("missing")).loadAll());
    }

    @Test
    void should_delete_an_assignment() {
        SqliteScheduleAssignmentStore store = new SqliteScheduleAssignmentStore(folder.resolve("test.db"));
        store.save(ANA);
        store.delete("a1");
        assertThrows(ScheduleAssignmentNotFoundException.class, () -> store.load("a1"));
    }
}
