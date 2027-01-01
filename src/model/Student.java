package model;

public class Student extends User {

    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public String getDashboardName() {
        return "StudentDashboard";
    }
}
