package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.Avatar;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;
import software.ulpgc.controlpresencia.uikit.ViewSwitcher;

import javax.swing.*;
import java.awt.*;

public class EmployeesSection implements Section {
    private final EmployeeClient employees;
    private final JTextField nameField = Theme.field("Nombre del empleado");
    private final CardList list = new CardList();

    public EmployeesSection(EmployeeClient employees) {
        this.employees = employees;
    }

    @Override
    public JComponent view() {
        return new ViewSwitcher("Ver empleados", list, "Dar de alta", form());
    }

    @Override
    public void refresh() {
        ErrorReporter.run(list, this::showEmployees);
    }

    private void showEmployees() {
        list.clear();
        employees.all().forEach(employee -> list.add(cardOf(employee)));
    }

    private RoundPanel form() {
        RoundPanel card = new RoundPanel();
        card.add(Theme.title("Dar de alta"));
        card.add(Box.createVerticalStrut(18));
        card.add(nameField);
        card.add(Box.createVerticalStrut(16));
        card.add(Theme.button("Dar de alta", Theme.ACCENT, () -> ErrorReporter.run(card, this::register)));
        return card;
    }

    private void register() {
        employees.register(nameField.getText());
        nameField.setText("");
        refresh();
    }

    private RoundPanel cardOf(Employee employee) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 0));
        card.add(new Avatar(30).show(employee.name()));
        card.add(Theme.label(employee.name(), 15f, Font.BOLD, Theme.TEXT));
        return card;
    }
}
