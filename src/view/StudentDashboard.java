package view;

import controller.ApplicationController;
import controller.ReportController;
import model.Student;
import java.awt.BorderLayout;
import javax.swing.*;

public class StudentDashboard extends JPanel {
    private final Student student;
    private final ApplicationController controller = new ApplicationController();
    private final JPanel content = new JPanel(new BorderLayout());

    public StudentDashboard(Student student) {
        this.student = student;
        showDashboard();
    }

    public void showDashboard() {
        removeAll();
        setLayout(new BorderLayout());
        JPanel menu = new JPanel();
        menu.add(new JLabel("Student: " + student.getName()));
        menu.add(button("Browse", this::openBrowse));
        menu.add(button("My Status", this::openStatus));
        menu.add(button("Weekly Report", this::openSubmitReport));
        menu.add(button("Switch Profile", () -> {
            MainFrame frame = (MainFrame) SwingUtilities.getWindowAncestor(this);
            frame.showRoleSelection();
        }));
        add(menu, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        openBrowse();
    }

    public void openBrowse() { open(new BrowseScreen(student, controller)); }
    public void openStatus() { open(new StatusScreen(student, controller)); }
    public void openSubmitReport() { open(new SubmitReportScreen(student, new ReportController())); }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        return b;
    }

    private void open(JPanel screen) {
        content.removeAll();
        content.add(screen);
        content.revalidate();
        content.repaint();
    }
}
