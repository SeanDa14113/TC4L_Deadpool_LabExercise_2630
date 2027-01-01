package view;

import controller.RoleController;
import data.SampleData;
import model.Student;
import model.User;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {
    private final RoleController roleController = new RoleController();
    private JPanel currentPanel;

    public MainFrame() {
        super("Industrial Training Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        showRoleSelection();
    }

    public void showRoleSelection() {
        show(new RoleSelectionScreen(roleController, this));
    }

    public void showDashboard(User user) {
        User selected = roleController.selectRole(user);
        String name = selected.getDashboardName();
        switch (name) {
            case "StudentDashboard":
                show(new StudentDashboard((Student) selected));
                break;
            case "CoordinatorDashboard":
                show(new CoordinatorDashboard(selected));
                break;
            // Add the two supervisor dashboards here when they are written
            default:
                JOptionPane.showMessageDialog(this, name + " is not ready yet.");
        }
    }

    private void show(JPanel panel) {
        currentPanel = panel;
        setContentPane(currentPanel);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SampleData.load();
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
