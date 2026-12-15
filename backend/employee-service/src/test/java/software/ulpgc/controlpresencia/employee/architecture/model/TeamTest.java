package software.ulpgc.controlpresencia.employee.architecture.model;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {
    @Test
    void should_add_a_member() {
        Team kitchen = new Team("t1", "Cocina", Set.of());
        assertEquals(Set.of("e1"), kitchen.add("e1").members());
    }

    @Test
    void should_keep_a_member_only_once() {
        Team kitchen = new Team("t1", "Cocina", Set.of("e1"));
        assertEquals(Set.of("e1"), kitchen.add("e1").members());
    }

    @Test
    void should_know_who_is_a_member() {
        Team kitchen = new Team("t1", "Cocina", Set.of("e1"));
        assertTrue(kitchen.hasMember("e1"));
        assertFalse(kitchen.hasMember("e2"));
    }

    @Test
    void should_not_change_the_original_team() {
        Team kitchen = new Team("t1", "Cocina", Set.of());
        kitchen.add("e1");
        assertEquals(Set.of(), kitchen.members());
    }
}
