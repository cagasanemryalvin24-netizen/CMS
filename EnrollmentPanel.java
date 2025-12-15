import java.awt.*;
import java.io.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EnrollmentPanel extends JPanel {

    DefaultTableModel model;
    HashMap<String, String> courseMap = new HashMap<>();

    public EnrollmentPanel() {
        setLayout(new BorderLayout());

        loadCourses();

        String[] cols = {"Student Name", "Course Code", "Course Name"};
        model = new DefaultTableModel(cols, 0);
        loadEnrollments();

        JTable table = new JTable(model);

        JTextField studentField = new JTextField(10);
        JTextField courseCodeField = new JTextField(10);

        JButton enrollBtn = new JButton("Enroll Student");
        JButton deleteBtn = new JButton("Delete Selected");   // 🆕
        JButton saveBtn = new JButton("Save Enrollment");


enrollBtn.addActionListener(e -> {
    String student = studentField.getText();
    String code = courseCodeField.getText();

    if (!courseMap.containsKey(code)) {
        JOptionPane.showMessageDialog(this, "Course code not found!");
        return;
    }

    String courseName = courseMap.get(code);

    model.addRow(new Object[]{student, code, courseName});

    addToGradesIfNotExists(student, code, courseName);

    studentField.setText("");
    courseCodeField.setText("");
});
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete");
            }
        });

        saveBtn.addActionListener(e -> saveEnrollments());

        JPanel top = new JPanel();
        top.add(new JLabel("Student:"));
        top.add(studentField);
        top.add(new JLabel("Course Code:"));
        top.add(courseCodeField);
        top.add(enrollBtn);
        top.add(deleteBtn);
        top.add(saveBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadCourses() {
        try (BufferedReader br = new BufferedReader(new FileReader("courses.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                courseMap.put(data[0], data[1]);
            }
        } catch (Exception ignored) {}
    }

    private void saveEnrollments() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("enrollments.txt"))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(
                        model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "," +
                        model.getValueAt(i, 2)
                );
            }
        } catch (Exception ignored) {}
    }

    private void loadEnrollments() {
        try (BufferedReader br = new BufferedReader(new FileReader("enrollments.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (Exception ignored) {}
    }
    private void addToGradesIfNotExists(String student, String code, String name) {
    try {
        File file = new File("grades.txt");

        if (!file.exists()) {
            file.createNewFile();
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] d = line.split(",");
            if (d.length >= 2 && d[0].equals(student) && d[1].equals(code)) {
                br.close();
                return; 
            }
        }
        br.close();

        PrintWriter pw = new PrintWriter(new FileWriter(file, true));
        pw.println(student + "," + code + "," + name + ",");
        pw.close();

     } catch (Exception e) {
        e.printStackTrace();
        }
    }

}
