package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

public class PostgresClockingStore implements ClockingStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS clockings (id TEXT PRIMARY KEY, employee_id TEXT NOT NULL, data TEXT NOT NULL)";
    private static final String CREATE_INDEX = "CREATE INDEX IF NOT EXISTS clockings_by_employee ON clockings (employee_id)";
    private static final String SAVE = "INSERT INTO clockings (id, employee_id, data) VALUES (?, ?, ?)";
    private static final String LOAD_OF = "SELECT data FROM clockings WHERE employee_id = ?";
    private final DataSource database;
    private final Gson gson = ClockingGson.create();

    public PostgresClockingStore(DataSource database) {
        this.database = database;
        update(CREATE);
        update(CREATE_INDEX);
    }

    @Override
    public void save(Clocking clocking) {
        update(SAVE, clocking.id(), clocking.employeeId(), gson.toJson(clocking));
    }

    @Override
    public List<Clocking> loadOf(String employeeId) {
        return query(LOAD_OF, employeeId);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Clocking> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return clockingsFrom(statement.executeQuery());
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

    private List<Clocking> clockingsFrom(ResultSet rows) throws SQLException {
        List<Clocking> clockings = new ArrayList<>();
        while (rows.next()) {
            clockings.add(gson.fromJson(rows.getString("data"), Clocking.class));
        }
        return clockings;
    }

    private Connection connect() throws SQLException {
        return database.getConnection();
    }
}
