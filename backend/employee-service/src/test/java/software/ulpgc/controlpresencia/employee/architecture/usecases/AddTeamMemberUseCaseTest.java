package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteEmployeeStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteTeamStore;

import java.nio.file.Path;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AddTeamMemberUseCaseTest {
    @TempDir
    Path folder;
    private SqliteTeamStore teams;
    private AddTeamMemberUseCase useCase;

    @BeforeEach
    void setUp() {
        teams = new SqliteTeamStore(folder.resolve("teams"));
        SqliteEmployeeStore employees = new SqliteEmployeeStore(folder.resolve("employees"));
        teams.save(new Team("t1", "Cocina", Set.of()));
        employees.save(new Employee("e1", "Ana"));
        useCase = new AddTeamMemberUseCase(teams, employees);
    }

    @Test
    void should_add_an_existing_employee_and_save_the_team() {
        useCase.execute("t1", "e1");
        assertEquals(Set.of("e1"), teams.load("t1").members());
    }

    @Test
    void should_fail_and_not_change_the_team_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCase.execute("t1", "nobody"));
        assertEquals(Set.of(), teams.load("t1").members());
    }

    @Test
    void should_fail_when_the_team_does_not_exist() {
        assertThrows(TeamNotFoundException.class, () -> useCase.execute("nope", "e1"));
    }
}
