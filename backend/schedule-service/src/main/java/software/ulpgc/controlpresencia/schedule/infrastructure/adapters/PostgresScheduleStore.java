package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleCalendar;
import software.ulpgc.controlpresencia.schedule.architecture.domain.ScheduleNotFoundException;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.sql.DataSource;

public class PostgresScheduleStore implements ScheduleStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS schedules (id TEXT PRIMARY KEY, data TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO schedules (id, data) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET data = EXCLUDED.data";
    private static final String LOAD = "SELECT id, data FROM schedules WHERE id = ?";
    private static final String LOAD_ALL = "SELECT id, data FROM schedules";
    private final DataSource database;
    private final Gson gson = ScheduleGson.create();

    public PostgresScheduleStore(DataSource database) {
        this.database = database;
        update(CREATE);
    }

    @Override
    public void save(String id, ScheduleCalendar calendar) {
        update(SAVE, id, gson.toJson(calendar));
    }

    @Override
    public ScheduleCalendar load(String id) {
        Map<String, ScheduleCalendar> calendars = query(LOAD, id);
        if (calendars.isEmpty()) {
            throw new ScheduleNotFoundException("Schedule not found: " + id);
        }
        return calendars.get(id);
    }

    @Override
    public Map<String, ScheduleCalendar> loadAll() {
        return query(LOAD_ALL);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Map<String, ScheduleCalendar> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return calendarsFrom(statement.executeQuery());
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

    private Map<String, ScheduleCalendar> calendarsFrom(ResultSet rows) throws SQLException {
        Map<String, ScheduleCalendar> calendars = new LinkedHashMap<>();
        while (rows.next()) {
            calendars.put(rows.getString("id"), gson.fromJson(rows.getString("data"), ScheduleCalendar.class));
        }
        return calendars;
    }

    private Connection connect() throws SQLException {
        return database.getConnection();
    }
}
