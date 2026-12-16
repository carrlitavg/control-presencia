package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;

import java.nio.file.Path;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteClockingStoreTest {
    private static final ZonedDateTime MORNING = ZonedDateTime.of(2027, 1, 11, 8, 0, 0, 0, ZoneId.of("Atlantic/Canary"));
    private static final Clocking ANA_IN = Clocking.in("c1", "e1", MORNING);
    private static final Clocking ANA_OUT = Clocking.out("c2", "e1", MORNING.withHour(15));

    @TempDir
    Path folder;

    @Test
    void should_load_the_same_clocking_that_was_saved() {
        SqliteClockingStore store = new SqliteClockingStore(folder.resolve("test.db"));
        store.save(ANA_IN);
        assertEquals(List.of(ANA_IN), store.loadAll());
    }

    @Test
    void should_load_all_the_saved_clockings() {
        SqliteClockingStore store = new SqliteClockingStore(folder.resolve("test.db"));
        store.save(ANA_IN);
        store.save(ANA_OUT);
        assertEquals(2, store.loadAll().size());
        assertTrue(store.loadAll().containsAll(List.of(ANA_IN, ANA_OUT)));
    }

    @Test
    void should_load_nothing_when_the_table_is_empty() {
        assertEquals(List.of(), new SqliteClockingStore(folder.resolve("clockings")).loadAll());
    }
}
