package software.ulpgc.controlpresencia.clockingapp.infrastructure.ui;

import software.ulpgc.controlpresencia.clockingapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.clockingapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class WelcomePanel extends RoundPanel {
    private final JComboBox<Employee> employeeBox = new JComboBox<>();

    public WelcomePanel(EmployeeClient employees, Consumer<Employee> enter) {
        setPreferredSize(new Dimension(380, 250));
        add(Theme.title("Control de presencia"));
        add(Box.createVerticalStrut(6));
        add(Theme.subtitle("Elige tu nombre para fichar"));
        add(Box.createVerticalStrut(28));
        employeeBox.setMaximumSize(new Dimension(280, 38));
        add(employeeBox);
        add(Box.createVerticalStrut(22));
        add(Theme.button("Entrar", Theme.ACCENT, () -> enter.accept((Employee) employeeBox.getSelectedItem())));
        employees.all().forEach(employeeBox::addItem);
    }
}
