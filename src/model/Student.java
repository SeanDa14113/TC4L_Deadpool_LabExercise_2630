package model;

import view.StudentDashboard;
import javax.swing.JPanel;

public class Student extends User {

    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public JPanel getDashboard() {
        return new StudentDashboard(this);
    }
}
