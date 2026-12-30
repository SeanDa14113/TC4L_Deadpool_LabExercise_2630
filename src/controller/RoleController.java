package controller;

import data.DataStore;
import model.User;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class RoleController {
    private final DataStore store = DataStore.getInstance();

    public List<User> listUsers() {
        return new ArrayList<>(store.getUsers());
    }

    public JPanel selectRole(User user) {
        return user.getDashboard();
    }
}
