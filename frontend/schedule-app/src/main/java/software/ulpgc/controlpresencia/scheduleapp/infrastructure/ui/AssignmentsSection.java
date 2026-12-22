package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Assignee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.AssignmentClient;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.DateField;
import software.ulpgc.controlpresencia.uikit.RefreshingComboBox;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;
import software.ulpgc.controlpresencia.uikit.ViewSwitcher;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AssignmentsSection implements Section {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final EmployeeClient employees;
    private final ScheduleClient schedules;
    private final AssignmentClient assignments;
    private final JComboBox<AssigneeType> typeBox = new JComboBox<>(AssigneeType.values());
    private final CardList list = new CardList();
    private final RefreshingComboBox<Assignee> assigneeBox = new RefreshingComboBox<>(this::assignees, "No hay nadie todavía");
    private final RefreshingComboBox<Schedule> scheduleBox;
    private final DateField sinceField = new DateField(LocalDate.now());
    private final DateField untilField = new DateField(LocalDate.now().plusYears(1));

    public AssignmentsSection(EmployeeClient employees, ScheduleClient schedules, AssignmentClient assignments) {
        this.employees = employees;
        this.schedules = schedules;
        this.assignments = assignments;
        this.scheduleBox = new RefreshingComboBox<>(() -> ErrorReporter.listOrNone(list, schedules::all), "No hay horarios todavía");
        typeBox.addActionListener(e -> assigneeBox.reload());
    }

    @Override
    public JComponent view() {
        return new ViewSwitcher("Ver asignaciones", list, "Asignar horario", form());
    }

    @Override
    public void refresh() {
        ErrorReporter.run(list, () -> {
            showAssignments();
            scheduleBox.reload();
            assigneeBox.reload();
        });
    }

    private RoundPanel form() {
        RoundPanel card = new RoundPanel();
        card.add(Theme.title("Asignar horario"));
        card.add(Box.createVerticalStrut(14));
        for (JComponent field : List.of(Theme.rounded(typeBox), assigneeBox, scheduleBox, dates())) {
            card.add(field);
            card.add(Box.createVerticalStrut(10));
        }
        card.add(Theme.button("Asignar", Theme.ACCENT, () -> ErrorReporter.run(card, this::assign)));
        return card;
    }

    private JPanel dates() {
        JPanel panel = Theme.panel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        panel.add(Theme.subtitle("Del"));
        panel.add(sinceField);
        panel.add(Theme.subtitle("al"));
        panel.add(untilField);
        return panel;
    }

    private void assign() {
        if (assigneeBox.selected() == null || scheduleBox.selected() == null) {
            Theme.error(list, "Elige a quién y qué horario");
            return;
        }
        assignments.assign(scheduleBox.selected().id(), assigneeBox.selected().id(), (AssigneeType) typeBox.getSelectedItem(),
                sinceField.date(), untilField.date());
        showAssignments();
    }

    private List<Assignee> assignees() {
        if (typeBox.getSelectedItem() == AssigneeType.Employee) {
            return ErrorReporter.listOrNone(list, () -> List.copyOf(employees.all()));
        }
        return ErrorReporter.listOrNone(list, () -> List.copyOf(employees.teams()));
    }

    private void showAssignments() {
        Map<String, String> names = names();
        list.clear();
        assignments.all().forEach(assignment -> list.add(cardOf(assignment, names)));
    }

    private Map<String, String> names() {
        Map<String, String> names = new HashMap<>();
        employees.all().forEach(employee -> names.put(employee.id(), employee.name()));
        employees.teams().forEach(team -> names.put(team.id(), team.name()));
        schedules.all().forEach(schedule -> names.put(schedule.id(), schedule.name()));
        return names;
    }

    private RoundPanel cardOf(ScheduleAssignment assignment, Map<String, String> names) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(12, 0));
        JPanel text = Theme.panel(new GridLayout(2, 1, 0, 2));
        text.add(Theme.left(Theme.label(names.get(assignment.assigneeId()) + "  ·  " + names.get(assignment.scheduleId()), 15f, Font.BOLD, Theme.TEXT)));
        text.add(Theme.left(Theme.label("Del " + assignment.since().format(DATE) + " al " + assignment.until().format(DATE), 14f, Font.PLAIN, Theme.MUTED)));
        card.add(text, BorderLayout.CENTER);
        card.add(Theme.button("Quitar", Theme.RED, () -> ErrorReporter.run(card, () -> confirmUnassign(assignment))), BorderLayout.EAST);
        return card;
    }

    private void confirmUnassign(ScheduleAssignment assignment) {
        if (Theme.confirm(list, "¿Seguro que quieres quitar este horario?")) {
            assignments.unassign(assignment.id());
            showAssignments();
        }
    }
}
