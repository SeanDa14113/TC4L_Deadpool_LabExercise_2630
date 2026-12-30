package view;

import controller.ApplicationController;
import model.Application;
import model.Opportunity;
import model.Student;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StatusScreen extends JPanel {
    private final Student student;
    private final ApplicationController controller;
    private final DefaultTableModel model = Tables.model("Company", "Position", "Status");

    public StatusScreen(Student student, ApplicationController controller) {
        super(new BorderLayout());
        this.student = student;
        this.controller = controller;
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        showStatus();
    }

    public void showStatus() {
        model.setRowCount(0);
        for (Application a : controller.viewStatus(student)) {
            Opportunity o = a.getOpportunity();
            model.addRow(new Object[] {o.getCompany().getName(), o.getPosition(), a.getStatus()});
        }
    }
}
