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
import java.util.ArrayList;
import java.util.List;

public class AssignmentsSection implements Section {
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
        scheduleBox.reload();
        assigneeBox.reload();
        ErrorReporter.run(list, this::refreshAssignments);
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
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        panel.setOpaque(false);
        panel.add(Theme.subtitle("Del"));
        panel.add(sinceField);
        panel.add(Theme.subtitle("al"));
        panel.add(untilField);
        return panel;
    }

    private void assign() {
        if (selected() == null || scheduleBox.selected() == null) {
            ErrorReporter.show(list, "Elige a quién y qué horario");
            return;
        }
        assignments.assign(scheduleBox.selected().id(), selected().id(), (AssigneeType) typeBox.getSelectedItem(),
                sinceField.date(), untilField.date());
        refreshAssignments();
    }

    private List<Assignee> assignees() {
        if (typeBox.getSelectedItem() == AssigneeType.Employee) {
            return ErrorReporter.listOrNone(list, () -> List.copyOf(employees.all()));
        }
        return ErrorReporter.listOrNone(list, () -> List.copyOf(employees.teams()));
    }

    private void refreshAssignments() {
        list.clear();
        for (Assignee assignee : everyone()) {
            assignments.assignmentsOf(assignee.id()).forEach(assignment -> list.add(cardOf(assignee, assignment)));
        }
    }

    private List<Assignee> everyone() {
        List<Assignee> everyone = new ArrayList<>(employees.all());
        everyone.addAll(employees.teams());
        return everyone;
    }

    private RoundPanel cardOf(Assignee assignee, ScheduleAssignment assignment) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(12, 0));
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.add(left(Theme.label(assignee.name() + "  ·  " + nameOf(assignment.scheduleId()), 15f, Font.BOLD, Theme.TEXT)));
        text.add(left(Theme.label(assignment.since() + "  →  " + assignment.until(), 14f, Font.PLAIN, Theme.MUTED)));
        card.add(text, BorderLayout.CENTER);
        card.add(Theme.button("Quitar", Theme.RED, () -> ErrorReporter.run(card, () -> confirmUnassign(assignment))), BorderLayout.EAST);
        return card;
    }

    private JLabel left(JLabel label) {
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }

    private void confirmUnassign(ScheduleAssignment assignment) {
        if (Theme.confirm(list, "¿Seguro que quieres quitar el horario " + nameOf(assignment.scheduleId()) + "?")) {
            assignments.unassign(assignment.id());
            refreshAssignments();
        }
    }

    private String nameOf(String scheduleId) {
        for (int i = 0; i < scheduleBox.getItemCount(); i++) {
            if (scheduleBox.getItemAt(i).id().equals(scheduleId)) {
                return scheduleBox.getItemAt(i).name();
            }
        }
        return scheduleId;
    }

    private Assignee selected() {
        return assigneeBox.selected();
    }
}
