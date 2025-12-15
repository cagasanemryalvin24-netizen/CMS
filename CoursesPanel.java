import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CoursesPanel extends JPanel {
    DefaultTableModel model;

    public CoursesPanel(String role) {
        setLayout(new BorderLayout());

        String[] cols = {"Course Code", "Course Name", "Instructor"};
        model = new DefaultTableModel(cols, 0);
        loadCourses();

        JTable table = new JTable(model);


        JTextField codeField = new JTextField(8);
        JTextField nameField = new JTextField(12);
        JTextField instructorField = new JTextField(10);

        JButton addBtn = new JButton("Add Course");
        JButton removeBtn = new JButton("Remove Selected");
        JButton saveBtn = new JButton("Save Courses");


        boolean canEdit = !role.equals("Student");
        addBtn.setEnabled(canEdit);
        removeBtn.setEnabled(canEdit);
        saveBtn.setEnabled(canEdit);

        addBtn.addActionListener(e -> {
            if (!codeField.getText().isEmpty() && !nameField.getText().isEmpty()) {
                model.addRow(new Object[]{
                        codeField.getText(),
                        nameField.getText(),
                        instructorField.getText()
                });
                codeField.setText("");
                nameField.setText("");
                instructorField.setText("");
            }
        });

        removeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) model.removeRow(row);
        });

        saveBtn.addActionListener(e -> saveCourses());

        JPanel top = new JPanel();
        top.add(new JLabel("Code:"));
        top.add(codeField);
        top.add(new JLabel("Name:"));
        top.add(nameField);
        top.add(new JLabel("Instructor:"));
        top.add(instructorField);
        top.add(addBtn);

        JPanel bottom = new JPanel();
        bottom.add(removeBtn);
        bottom.add(saveBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void saveCourses() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("courses.txt"))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(model.getValueAt(i,0) + "," + model.getValueAt(i,1) + "," + model.getValueAt(i,2));
            }
        } catch (Exception ignored) {}
    }

    private void loadCourses() {
        try (BufferedReader br = new BufferedReader(new FileReader("courses.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (Exception ignored) {}
    }
}