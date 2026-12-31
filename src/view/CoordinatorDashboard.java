package view;

import controller.PlacementController;
import model.User;
import javax.swing.*;
import java.awt.*;

public class CoordinatorDashboard extends JPanel {
    private final User coordinator;
    private final PlacementController controller = new PlacementController();
    private final JPanel content = new JPanel(new BorderLayout());
    private final JLabel heading = new JLabel();

    public CoordinatorDashboard(User coordinator) {
        super(new BorderLayout(0,16));
        this.coordinator = coordinator;
        setBorder(BorderFactory.createEmptyBorder(18,22,20,22));
        JPanel top = new JPanel(new BorderLayout(0,14));
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setForeground(new Color(25,60,95));
        top.add(heading, BorderLayout.NORTH);
        JPanel menu = new JPanel(new GridLayout(1,3,8,0));
        menu.add(button("Companies & jobs", this::openOpportunities));
        menu.add(button("Applications", this::openApproval));
        menu.add(button("Switch Profile", () -> {
            Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof MainFrame) ((MainFrame) window).showRoleSelection();
        }));
        top.add(menu);
        add(top, BorderLayout.NORTH);
        add(content);
        showDashboard();
    }

    static JButton button(String title, Runnable action) {
        JButton button = new JButton(title);
        button.addActionListener(event -> {
            try { action.run(); }
            catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(button, ex.getMessage(), "Check selection", JOptionPane.WARNING_MESSAGE);
            }
        });
        return button;
    }

    private void display(String title, JPanel panel) {
        heading.setText(title + "   /   " + coordinator.getName());
        content.removeAll();
        content.add(panel);
        content.revalidate();
        content.repaint();
    }

    public void showDashboard() { openApproval(); }
    public void openOpportunities() { display("Companies & jobs", new OpportunityScreen()); }
    public void openApproval() { display("Applications (" + controller.listApplications().size() + ")", new ApprovalScreen()); }
}
