package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

public class PostgresEmployeeStore implements EmployeeStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS employees (id TEXT PRIMARY KEY, data TEXT NOT NULL)";
    private static final String SAVE = "INSERT INTO employees (id, data) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET data = EXCLUDED.data";
    private static final String LOAD = "SELECT data FROM employees WHERE id = ?";
    private static final String LOAD_ALL = "SELECT data FROM employees";
    private final DataSource database;
    private final Gson gson = new Gson();

    public PostgresEmployeeStore(DataSource database) {
        this.database = database;
        update(CREATE);
    }

    @Override
    public void save(Employee employee) {
        update(SAVE, employee.id(), gson.toJson(employee));
    }

    @Override
    public Employee load(String id) {
        List<Employee> employees = query(LOAD, id);
        if (employees.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found: " + id);
        }
        return employees.getFirst();
    }

    @Override
    public List<Employee> loadAll() {
        return query(LOAD_ALL);
    }

    private void update(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> query(String sql, Object... values) {
        try (Connection connection = connect(); PreparedStatement statement = prepare(connection, sql, values)) {
            return employeesFrom(statement.executeQuery());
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

    private List<Employee> employeesFrom(ResultSet rows) throws SQLException {
        List<Employee> employees = new ArrayList<>();
        while (rows.next()) {
            employees.add(gson.fromJson(rows.getString("data"), Employee.class));
        }
        return employees;
    }

    private Connection connect() throws SQLException {
        return database.getConnection();
    }
}
