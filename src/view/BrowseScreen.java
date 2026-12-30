package view;

import controller.ApplicationController;
import model.Opportunity;
import model.Student;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BrowseScreen extends JPanel {
    private final Student student;
    private final ApplicationController controller;
    private final DefaultTableModel model = Tables.model("Company", "Position", "Capacity");
    private final JTable table = new JTable(model);
    private List<Opportunity> opportunities;

    public BrowseScreen(Student student, ApplicationController controller) {
        super(new BorderLayout());
        this.student = student;
        this.controller = controller;
        JButton apply = new JButton("Apply Selected (Ctrl+click for more than one)");
        apply.addActionListener(e -> applySelected());
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(apply, BorderLayout.SOUTH);
        showOpportunities();
    }

    public void showOpportunities() {
        opportunities = controller.listOpportunities();
        model.setRowCount(0);
        for (Opportunity o : opportunities) {
            model.addRow(new Object[] {o.getCompany().getName(), o.getPosition(), o.getCapacity()});
        }
    }

    public void applySelected() {
        int[] rows = table.getSelectedRows();
        if (rows.length == 0) {
            JOptionPane.showMessageDialog(this, "Select at least one placement.");
            return;
        }
        StringBuilder message = new StringBuilder();
        for (int row : rows) {
            Opportunity o = opportunities.get(row);
            try {
                controller.apply(student, o);
                message.append("Applied for ").append(o.getPosition()).append(".\n");
            } catch (IllegalStateException ex) {
                message.append(ex.getMessage()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(this, message.toString());
    }
}
