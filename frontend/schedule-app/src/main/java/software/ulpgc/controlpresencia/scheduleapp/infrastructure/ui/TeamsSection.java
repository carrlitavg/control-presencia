package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Team;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class TeamsSection implements Section {
    private final EmployeeClient employees;
    private final JTextField nameField = Theme.field("Nombre del equipo", 16);
    private final JComboBox<Team> teamBox = new JComboBox<>();
    private final JComboBox<Employee> employeeBox = new JComboBox<>();
    private final CardList list = new CardList();

    public TeamsSection(EmployeeClient employees) {
        this.employees = employees;
    }

    @Override
    public JComponent view() {
        return Theme.columns(form(), list);
    }

    @Override
    public void refresh() {
        List<Employee> all = employees.all();
        teamBox.removeAllItems();
        employeeBox.removeAllItems();
        all.forEach(employeeBox::addItem);
        list.clear();
        employees.teams().forEach(team -> {
            teamBox.addItem(team);
            list.add(cardOf(team, all));
        });
    }

    private RoundPanel form() {
        RoundPanel card = new RoundPanel();
        card.add(Theme.title("Crear equipo"));
        card.add(Box.createVerticalStrut(14));
        card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(Theme.button("Crear equipo", Theme.ACCENT, () -> ErrorReporter.run(card, this::create)));
        card.add(Box.createVerticalStrut(28));
        card.add(Theme.title("Añadir miembro"));
        card.add(Box.createVerticalStrut(14));
        card.add(Theme.rounded(teamBox));
        card.add(Box.createVerticalStrut(10));
        card.add(Theme.rounded(employeeBox));
        card.add(Box.createVerticalStrut(12));
        card.add(Theme.button("Añadir al equipo", Theme.ACCENT, () -> ErrorReporter.run(card, this::addMember)));
        return card;
    }

    private void create() {
        employees.createTeam(nameField.getText());
        nameField.setText("");
        refresh();
    }

    private void addMember() {
        employees.addMember(((Team) teamBox.getSelectedItem()).id(), ((Employee) employeeBox.getSelectedItem()).id());
        refresh();
    }

    private RoundPanel cardOf(Team team, List<Employee> all) {
        RoundPanel card = new RoundPanel();
        card.add(left(Theme.label(team.name(), 16f, Font.BOLD, Theme.TEXT)));
        card.add(Box.createVerticalStrut(4));
        card.add(left(Theme.label(membersOf(team, all), 14f, Font.PLAIN, Theme.MUTED)));
        return card;
    }

    private String membersOf(Team team, List<Employee> all) {
        if (team.members().isEmpty()) {
            return "Sin miembros";
        }
        return all.stream().filter(employee -> team.members().contains(employee.id())).map(Employee::name).collect(Collectors.joining(", "));
    }

    private JLabel left(JLabel label) {
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
}
