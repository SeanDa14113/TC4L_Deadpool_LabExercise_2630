package view;

import controller.ReportController;
import model.Placement;
import model.ReportStatus;
import model.Student;
import model.WeeklyReport;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SubmitReportScreen extends JPanel {
    private final Student student;
    private final ReportController controller;
    private final JComboBox<String> placementBox = new JComboBox<>();
    private final JSpinner week = new JSpinner(new SpinnerNumberModel(1, 1, 52, 1));
    private final JTextArea summary = new JTextArea(4, 40);
    private final DefaultTableModel model = Tables.model("Week", "Summary", "Status", "Feedback");
    private final JTable table = new JTable(model);
    private List<Placement> placements;
    private List<WeeklyReport> reports;

    public SubmitReportScreen(Student student, ReportController controller) {
        super(new BorderLayout());
        this.student = student;
        this.controller = controller;
        showPlacements();
        if (placements.isEmpty()) {
            add(new JLabel("You can submit reports after your placement is approved.",
                    SwingConstants.CENTER));
            return;
        }
        JPanel top = new JPanel(new GridLayout(2, 2));
        top.add(new JLabel("Placement:"));
        top.add(placementBox);
        top.add(new JLabel("Week:"));
        top.add(week);

        JButton submit = new JButton("Submit New Report");
        submit.addActionListener(e -> submit());
        JButton revise = new JButton("Submit Revision of Selected");
        revise.addActionListener(e -> submitRevision());
        JPanel buttons = new JPanel();
        buttons.add(submit);
        buttons.add(revise);

        JPanel form = new JPanel(new BorderLayout());
        form.add(new JLabel("Activity summary:"), BorderLayout.NORTH);
        form.add(new JScrollPane(summary), BorderLayout.CENTER);
        form.add(buttons, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
        placementBox.addActionListener(e -> showReports());
        showReports();
    }

    public void showPlacements() {
        placements = controller.listStudentPlacements(student);
        placementBox.removeAllItems();
        for (Placement p : placements) {
            placementBox.addItem(p.getApplication().getOpportunity().getPosition());
        }
    }

    public void submit() {
        send((Integer) week.getValue(), null);
    }

    public void submitRevision() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select the report to revise.");
            return;
        }
        WeeklyReport old = reports.get(row);
        send(old.getWeekNumber(), old);
    }

    private void send(int weekNumber, WeeklyReport revisionOf) {
        try {
            controller.submitReport(student, selected(), weekNumber, summary.getText(), revisionOf);
            summary.setText("");
            showReports();
            JOptionPane.showMessageDialog(this, "Report submitted.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private Placement selected() {
        return placements.get(placementBox.getSelectedIndex());
    }

    public void showReports() {
        reports = controller.listStudentReports(student, selected());
        model.setRowCount(0);
        for (WeeklyReport r : reports) {
            model.addRow(new Object[] {r.getWeekNumber(), r.getActivitySummary(),
                    statusText(r.getStatus()), r.getFeedback()});
        }
    }

    // Shows the status in the words used by the brief
    private String statusText(ReportStatus status) {
        switch (status) {
            case REVISION_REQUIRED: return "Revision Required";
            case REVIEWED: return "Reviewed";
            default: return "Pending";
        }
    }
}
