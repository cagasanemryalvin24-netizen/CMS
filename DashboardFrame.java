import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(String role) {
        setTitle("Course Management System - " + role);
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Courses", new CoursesPanel(role));
        tabs.add("Enrollment", new EnrollmentPanel());
        tabs.add("Grades", new GradesPanel());

        add(tabs);
        setVisible(true);
    }
}