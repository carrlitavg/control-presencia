package software.ulpgc.controlpresencia.assignment.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.assignment.architecture.domain.ScheduleAssignmentNotFoundException;
import software.ulpgc.controlpresencia.assignment.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.assignment.architecture.ports.ScheduleAssignmentStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

public class PostgresScheduleAssignmentStore implements ScheduleAssignmentStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS schedule_assignments (id TEXT PRIMARY KEY, assignee_id TEXT NOT NULL, data TEXT NOT NULL)";
    private static final String CREATE_INDEX = "CREATE INDEX IF NOT EXISTS schedule_assignments_by_assignee ON schedule_assignments (assignee_id)";
    private static final String SAVE = "INSERT INTO schedule_assignments (id, assignee_id, data) VALUES (?, ?, ?) ON CONFLICT (id) DO UPDATE SET data = EXCLUDED.data";
    private static final String LOAD = "SELECT data FROM schedule_assignments WHERE id = ?";
    private static final String LOAD_OF = "SELECT data FROM schedule_assignments WHERE assignee_id = ?";
    private static final String LOAD_ALL = "SELECT data FROM schedule_assignments";
    private static final String DELETE = "DELETE FROM schedule_assignments WHERE id = ?";
    private final DataSource database;
    private final Gson gson = ScheduleAssignmentGson.create();

    public PostgresScheduleAssignmentStore(DataSource database) {
        this.database = database;
        update(CREATE);
        update(CREATE_INDEX);
    }

    @Override
    public void save(ScheduleAssignment assignment) {
        update(SAVE, assignment.id(), assignment.assigneeId(), gson.toJson(assignment));
    }

    @Override
    public ScheduleAssignment load(String id) {
        List<ScheduleAssignment> assignments = query(LOAD, id);
        if (assignments.isEmpty()) {
            throw new ScheduleAssignmentNotFoundException("Schedule assignment not found: " + id);
        }
        return assignments.getFirst();
    }

    @Override
    public List<ScheduleAssignment> loadOf(String assigneeId) {
        return query(LOAD_OF, assigneeId);
    }

    @Override
    public List<ScheduleAssignment> loadAll() {
        return query(LOAD_ALL);
    }

    @Override
    public void delete(String id) {
        update(DELETE, id);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<ScheduleAssignment> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return assignmentsFrom(statement.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private PreparedStatement prepare(Connection connection, String sql, Object... values) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(sql);
        for (int i = 0; i < values.length; i++) {
            statement.setObject(i + 1, values[i]);
        }
        return statement;
    }

    private List<ScheduleAssignment> assignmentsFrom(ResultSet rows) throws SQLException {
        List<ScheduleAssignment> assignments = new ArrayList<>();
        while (rows.next()) {
            assignments.add(gson.fromJson(rows.getString("data"), ScheduleAssignment.class));
        }
        return assignments;
    }

    private Connection connect() throws SQLException {
        return database.getConnection();
    }
}
