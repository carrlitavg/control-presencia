package software.ulpgc.controlpresencia.scheduleapp.infrastructure.ui;

import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Assignee;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.AssigneeType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.Schedule;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleAssignment;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.AssignmentClient;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.EmployeeClient;
import software.ulpgc.controlpresencia.scheduleapp.architecture.ports.ScheduleClient;
import software.ulpgc.controlpresencia.uikit.CardList;
import software.ulpgc.controlpresencia.uikit.RoundPanel;
import software.ulpgc.controlpresencia.uikit.Section;
import software.ulpgc.controlpresencia.uikit.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AssignmentsSection implements Section {
    private final EmployeeClient employees;
    private final ScheduleClient schedules;
    private final AssignmentClient assignments;
    private final JComboBox<AssigneeType> typeBox = new JComboBox<>(AssigneeType.values());
    private final JComboBox<Assignee> assigneeBox = new JComboBox<>();
    private final JComboBox<Schedule> scheduleBox = new JComboBox<>();
    private final JTextField sinceField = Theme.field("Desde (AAAA-MM-DD)", 12);
    private final JTextField untilField = Theme.field("Hasta (AAAA-MM-DD)", 12);
    private final CardList list = new CardList();

    public AssignmentsSection(EmployeeClient employees, ScheduleClient schedules, AssignmentClient assignments) {
        this.employees = employees;
        this.schedules = schedules;
        this.assignments = assignments;
        typeBox.addActionListener(e -> ErrorReporter.run(list, this::refreshAssignees));
        assigneeBox.addActionListener(e -> ErrorReporter.run(list, this::refreshAssignments));
    }

    @Override
    public JComponent view() {
        return Theme.columns(form(), list);
    }

    @Override
    public void refresh() {
        scheduleBox.removeAllItems();
        schedules.all().forEach(scheduleBox::addItem);
        refreshAssignees();
    }

    private RoundPanel form() {
        RoundPanel card = new RoundPanel();
        card.add(Theme.title("Asignar horario"));
        card.add(Box.createVerticalStrut(14));
        for (JComponent field : List.of(Theme.rounded(typeBox), Theme.rounded(assigneeBox), Theme.rounded(scheduleBox), sinceField, untilField)) {
            card.add(field);
            card.add(Box.createVerticalStrut(10));
        }
        card.add(Theme.button("Asignar", Theme.ACCENT, () -> ErrorReporter.run(card, this::assign)));
        return card;
    }

    private void assign() {
        assignments.assign(((Schedule) scheduleBox.getSelectedItem()).id(), selected().id(), (AssigneeType) typeBox.getSelectedItem(),
                LocalDate.parse(sinceField.getText().trim()), LocalDate.parse(untilField.getText().trim()));
        refreshAssignments();
    }

    private void refreshAssignees() {
        assigneeBox.removeAllItems();
        if (typeBox.getSelectedItem() == AssigneeType.Employee) {
            employees.all().forEach(assigneeBox::addItem);
            return;
        }
        employees.teams().forEach(assigneeBox::addItem);
    }

    private void refreshAssignments() {
        list.clear();
        if (selected() != null) {
            assignments.assignmentsOf(selected().id()).forEach(assignment -> list.add(cardOf(assignment)));
        }
    }

    private RoundPanel cardOf(ScheduleAssignment assignment) {
        RoundPanel card = new RoundPanel();
        card.setLayout(new BorderLayout(12, 0));
        card.add(Theme.label(nameOf(assignment.scheduleId()), 15f, Font.BOLD, Theme.TEXT), BorderLayout.WEST);
        card.add(Theme.label(assignment.since() + "  →  " + assignment.until(), 14f, Font.PLAIN, Theme.MUTED), BorderLayout.CENTER);
        card.add(Theme.button("Quitar", Theme.RED, () -> ErrorReporter.run(card, () -> unassign(assignment))), BorderLayout.EAST);
        return card;
    }

    private void unassign(ScheduleAssignment assignment) {
        assignments.unassign(assignment.id());
        refreshAssignments();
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
        return (Assignee) assigneeBox.getSelectedItem();
    }
}
