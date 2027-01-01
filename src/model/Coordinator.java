package model;

public class Coordinator extends User {

    public Coordinator(String id, String name) {
        super(id, name);
    }

    @Override
    public String getDashboardName() {
        return "CoordinatorDashboard";
    }
}
