package view;

import controller.RoleController;
import model.User;
import java.util.List;
import javax.swing.*;

public class RoleSelectionScreen extends JPanel {
    private final RoleController controller;
    private final MainFrame frame;
    private final JComboBox<String> accounts = new JComboBox<>();
    private List<User> users;

    public RoleSelectionScreen(RoleController controller, MainFrame frame) {
        this.controller = controller;
        this.frame = frame;
        JButton select = new JButton("Continue");
        select.addActionListener(e -> selectUser());
        add(new JLabel("Select a profile:"));
        add(accounts);
        add(select);
        showAccounts();
    }

    public void showAccounts() {
        users = controller.listUsers();
        accounts.removeAllItems();
        for (User u : users) accounts.addItem(u.getName());
    }

    public void selectUser() {
        int i = accounts.getSelectedIndex();
        if (i >= 0) frame.showDashboard(users.get(i));
    }
}
