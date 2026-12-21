package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.domain.RequestFailedException;
import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.RefreshingComboBox;
import software.ulpgc.controlpresencia.uikit.Icons;
import software.ulpgc.controlpresencia.uikit.Logo;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class WelcomePanel extends RoundPanel {
    private final EmployeeClient employees;
    private final RefreshingComboBox<Employee> employeeBox = new RefreshingComboBox<>(this::employeesOrNone, "No hay empleados todavía");
    private final JLabel message = Theme.subtitle(" ");

    public WelcomePanel(EmployeeClient employees, Consumer<Employee> enter) {
        this.employees = employees;
        setPreferredSize(new Dimension(420, 430));
        add(new Logo(84, Icons.clock()));
        add(Box.createVerticalStrut(18));
        add(Theme.title("Control de presencia"));
        add(Box.createVerticalStrut(6));
        add(Theme.subtitle("¡Hola! Elige tu nombre para fichar"));
        add(Box.createVerticalStrut(28));
        add(employeeBox);
        add(Box.createVerticalStrut(22));
        add(Theme.button("Entrar", Theme.ACCENT, () -> enter(enter)));
        add(Box.createVerticalStrut(10));
        add(message);
        employeeBox.reload();
    }

    private void enter(Consumer<Employee> enter) {
        if (employeeBox.selected() == null) {
            message.setText("Primero elige tu nombre");
            return;
        }
        message.setText(" ");
        enter.accept(employeeBox.selected());
    }

    private List<Employee> employeesOrNone() {
        try {
            return employees.all();
        } catch (RequestFailedException e) {
            message.setText(e.getMessage());
            return List.of();
        }
    }
}
