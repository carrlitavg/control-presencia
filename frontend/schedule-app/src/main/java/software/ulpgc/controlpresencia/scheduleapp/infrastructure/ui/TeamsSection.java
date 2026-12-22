package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Employee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Team;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RefreshingComboBox;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;
import software.ulpgc.controlpresencia.uikit.ViewSwitcher;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class TeamsSection implements Section {
    private final EmployeeClient employees;
    private final JTextField nameField = Theme.field("Nombre del equipo");
    private final CardList list = new CardList();
    private final RefreshingComboBox<Team> teamBox;
    private final RefreshingComboBox<Employee> employeeBox;

    public TeamsSection(EmployeeClient employees) {
        this.employees = employees;
        this.teamBox = new RefreshingComboBox<>(() -> ErrorReporter.listOrNone(list, employees::teams), "No hay equipos todavía");
        this.employeeBox = new RefreshingComboBox<>(() -> ErrorReporter.listOrNone(list, employees::all), "No hay empleados todavía");
    }

    @Override
    public JComponent view() {
        return new ViewSwitcher("Ver equipos", list, "Crear o completar equipo", form());
    }

    @Override
    public void refresh() {
        ErrorReporter.run(list, this::showTeams);
    }

    private void showTeams() {
        List<Employee> all = employees.all();
        teamBox.reload();
        employeeBox.reload();
        list.clear();
        employees.teams().forEach(team -> list.add(cardOf(team, all)));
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
        card.add(teamBox);
        card.add(Box.createVerticalStrut(10));
        card.add(employeeBox);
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
        if (teamBox.selected() == null || employeeBox.selected() == null) {
            Theme.error(list, "Elige un equipo y una persona");
            return;
        }
        employees.addMember(teamBox.selected().id(), employeeBox.selected().id());
        refresh();
    }

    private RoundPanel cardOf(Team team, List<Employee> all) {
        RoundPanel card = new RoundPanel();
        card.add(Theme.left(Theme.label(team.name(), 16f, Font.BOLD, Theme.TEXT)));
        card.add(Box.createVerticalStrut(4));
        card.add(Theme.left(Theme.label(membersOf(team, all), 14f, Font.PLAIN, Theme.MUTED)));
        return card;
    }

    private String membersOf(Team team, List<Employee> all) {
        if (team.members().isEmpty()) {
            return "Sin miembros";
        }
        return "Miembros (" + team.members().size() + "): " + all.stream().filter(employee -> team.members().contains(employee.id())).map(Employee::name).collect(Collectors.joining(", "));
    }
}
