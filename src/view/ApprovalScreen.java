package view;

import controller.PlacementController;
import model.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;
import static view.CoordinatorDashboard.button;

public class ApprovalScreen extends JPanel {
    private final PlacementController controller = new PlacementController();
    private final JTable table = new JTable();
    private List<Application> rows;

    public ApprovalScreen() {
        super(new BorderLayout());
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table));
        JPanel actions = new JPanel();
        actions.add(button("Approve", this::approveSelected));
        actions.add(button("Reject", this::rejectSelected));
        add(actions, BorderLayout.SOUTH);
        showApplications();
    }

    public void showApplications() {
        rows = controller.listApplications();
        Object[][] values = new Object[rows.size()][5];
        for (int i=0; i<rows.size(); i++) {
            Application a = rows.get(i);
            Opportunity o = a.getOpportunity();
            values[i] = new Object[]{a.getId(), a.getStudent().getName(), o.getCompany().getName(),
                    o.getPosition(), a.getStatus()};
        }
        table.setModel(new javax.swing.table.DefaultTableModel(values,
                new String[]{"ID","Student","Company","Position","Status"}));
    }

    private Application selected() {
        if (table.getSelectedRow() < 0) throw new IllegalArgumentException("Select one application.");
        return rows.get(table.getSelectedRow());
    }

    public void approveSelected() { controller.approve(selected()); showApplications(); }
    public void rejectSelected() { controller.reject(selected()); showApplications(); }
}
