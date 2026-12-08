package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import software.ulpgc.controlpresencia.assignment.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleAssignmentGsonTest {
    @Test
    void should_read_back_the_assignment_it_wrote() {
        Gson gson = ScheduleAssignmentGson.create();
        ScheduleAssignment assignment = new ScheduleAssignment("a1", "s1", "e1", AssigneeType.Employee, LocalDate.of(2027, 1, 1), LocalDate.of(2027, 12, 31));
        assertEquals(assignment, gson.fromJson(gson.toJson(assignment), ScheduleAssignment.class));
    }
}
