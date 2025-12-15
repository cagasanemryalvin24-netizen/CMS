import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private final String ADMIN_PASS = "admin123";
    private final String INSTRUCTOR_PASS = "teach123";

    public LoginFrame() {
        setTitle("CMS Login");
        setSize(350, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JComboBox<String> roleBox = new JComboBox<>(new String[]{"Admin", "Instructor", "Student"});
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        panel.add(new JLabel("Role:"));
        panel.add(roleBox);
        panel.add(new JLabel("Username:"));
        panel.add(userField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);
        panel.add(new JLabel());
        panel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String role = roleBox.getSelectedItem().toString();
            String pass = new String(passField.getPassword());

            if (role.equals("Admin") && pass.equals(ADMIN_PASS)) {
                dispose();
                new DashboardFrame(role);
            } else if (role.equals("Instructor") && pass.equals(INSTRUCTOR_PASS)) {
                dispose();
                new DashboardFrame(role);
            } else if (role.equals("Student")) {
                dispose();
                new DashboardFrame(role);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid password");
            }
        });

        add(panel);
        setVisible(true);
    }
}