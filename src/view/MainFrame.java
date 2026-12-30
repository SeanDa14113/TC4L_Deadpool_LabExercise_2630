package view;

import controller.RoleController;
import data.SampleData;
import model.User;
import javax.swing.JFrame;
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
        show(roleController.selectRole(user));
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
