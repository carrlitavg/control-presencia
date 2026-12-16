package software.ulpgc.controlpresencia.employee.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.controlpresencia.employee.architecture.domain.EmployeeNotFoundException;
import software.ulpgc.controlpresencia.employee.architecture.model.Employee;
import software.ulpgc.controlpresencia.employee.architecture.ports.EmployeeStore;

import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteEmployeeStore implements EmployeeStore {
    private static final String CREATE = "CREATE TABLE IF NOT EXISTS employees (id TEXT PRIMARY KEY, data TEXT NOT NULL)";
    private static final String SAVE = "INSERT OR REPLACE INTO employees (id, data) VALUES (?, ?)";
    private static final String LOAD = "SELECT data FROM employees WHERE id = ?";
    private static final String LOAD_ALL = "SELECT data FROM employees";
    private final String url;
    private final Gson gson = new Gson();

    public SqliteEmployeeStore(Path file) {
        this.url = "jdbc:sqlite:" + file;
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
        return DriverManager.getConnection(url);
    }
}
