package controller;

import data.DataStore;
import model.User;
import java.util.ArrayList;
import java.util.List;

public class RoleController {
    private final DataStore store = DataStore.getInstance();

    public List<User> listUsers() {
        return new ArrayList<>(store.getUsers());
    }

    public User selectRole(User user) {
        return user;
    }
}
