package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.employee.architecture.domain.TeamNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Team;
import software.ulpgc.controlpresencia.employee.architecture.ports.TeamStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

public class PostgresTeamStore implements TeamStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS teams (id TEXT PRIMARY KEY, data TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO teams (id, data) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET data = EXCLUDED.data";
    private static final String LOAD = "SELECT data FROM teams WHERE id = ?";
    private static final String LOAD_ALL = "SELECT data FROM teams";
    private final DataSource database;
    private final Gson gson = new Gson();

    public PostgresTeamStore(DataSource database) {
        this.database = database;
        update(CREATE);
    }

    @Override
    public void save(Team team) {
        update(SAVE, team.id(), gson.toJson(team));
    }

    @Override
    public Team load(String id) {
        List<Team> teams = query(LOAD, id);
        if (teams.isEmpty()) {
            throw new TeamNotFoundException("Team not found: " + id);
        }
        return teams.getFirst();
    }

    @Override
    public List<Team> loadAll() {
        return query(LOAD_ALL);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Team> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return teamsFrom(statement.executeQuery());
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

    private List<Team> teamsFrom(ResultSet rows) throws SQLException {
        List<Team> teams = new ArrayList<>();
        while (rows.next()) {
            teams.add(gson.fromJson(rows.getString("data"), Team.class));
        }
        return teams;
    }

    private Connection connect() throws SQLException {
        return database.getConnection();
    }
}
