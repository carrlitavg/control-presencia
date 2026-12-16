package software.ulpgc.controlpresencia.employee.architecture.usecases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteEmployeeStore;
import software.ulpgc.controlpresencia.employee.infrastructure.adapters.SqliteTeamStore;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ViewEmployeeTeamsUseCaseTest {
    @TempDir
    Path folder;
    private ViewEmployeeTeamsUseCase useCase;

    @BeforeEach
    void setUp() {
        SqliteTeamStore teams = new SqliteTeamStore(folder.resolve("teams"));
        SqliteEmployeeStore employees = new SqliteEmployeeStore(folder.resolve("employees"));
        teams.save(new Team("t1", "Cocina", Set.of("e1")));
        teams.save(new Team("t2", "Sala", Set.of("e2")));
        employees.save(new Employee("e1", "Ana"));
        employees.save(new Employee("e3", "Luis"));
        useCase = new ViewEmployeeTeamsUseCase(teams, employees);
    }

    @Test
    void should_return_only_the_teams_the_employee_belongs_to() {
        assertEquals(List.of(new Team("t1", "Cocina", Set.of("e1"))), useCase.execute("e1"));
    }

    @Test
    void should_return_an_empty_list_when_the_employee_has_no_team() {
        assertEquals(List.of(), useCase.execute("e3"));
    }

    @Test
    void should_fail_when_the_employee_does_not_exist() {
        assertThrows(EmployeeNotFoundException.class, () -> useCase.execute("nobody"));
    }
}
