package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.clocking.architecture.model.Clocking;
import software.ulpgc.controlpresencia.clocking.architecture.ports.ClockingStore;

import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteClockingStore implements ClockingStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS clockings (id TEXT PRIMARY KEY, data TEXT NOT NULL)";
    private static final String SAVE = "INSERT OR REPLACE INTO clockings (id, data) VALUES (?, ?)";
    private static final String LOAD_ALL = "SELECT data FROM clockings";
    private final String url;
    private final Gson gson = ClockingGson.create();

    public SqliteClockingStore(Path file) {
        this.url = "jdbc:sqlite:" + file;
        update(CREATE);
    }

    @Override
    public void save(Clocking clocking) {
        update(SAVE, clocking.id(), gson.toJson(clocking));
    }

    @Override
    public List<Clocking> loadAll() {
        return query(LOAD_ALL);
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
        return DriverManager.getConnection(url);
    }
}
