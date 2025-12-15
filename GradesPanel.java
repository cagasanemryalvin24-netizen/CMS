import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GradesPanel extends JPanel {

    DefaultTableModel model;

    public GradesPanel() {
    setLayout(new BorderLayout());

    String[] cols = {"Student", "Course Code", "Course Name", "Grade"};
    model = new DefaultTableModel(cols, 0);

    JTable table = new JTable(model);

    JTextField gradeField = new JTextField(5);
    JButton addGradeBtn = new JButton("Add / Update Grade");
    JButton saveBtn = new JButton("Save Grades");
    JButton refreshBtn = new JButton("Refresh"); // 🆕

    addGradeBtn.addActionListener(e -> {
        int row = table.getSelectedRow();
        if (row != -1) {
            model.setValueAt(gradeField.getText(), row, 3);
            gradeField.setText("");
        }
    });

    saveBtn.addActionListener(e -> saveGrades());
    refreshBtn.addActionListener(e -> loadGrades());

    JPanel top = new JPanel();
    top.add(new JLabel("Grade:"));
    top.add(gradeField);
    top.add(addGradeBtn);
    top.add(saveBtn);
    top.add(refreshBtn);

    add(top, BorderLayout.NORTH);
    add(new JScrollPane(table), BorderLayout.CENTER);

    loadGrades();
    }
private void loadGrades() {
    model.setRowCount(0);

    try (BufferedReader br = new BufferedReader(new FileReader("grades.txt"))) {
        String line;
        while ((line = br.readLine()) != null) {
            model.addRow(line.split(","));
        }
    } catch (Exception ignored) {}
}
    private void reloadFromEnrollments() {
        model.setRowCount(0);

        File gradesFile = new File("grades.txt");
        if (gradesFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(gradesFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    model.addRow(line.split(","));
                }
                return;
            } catch (IOException ignored) {}
        }

        try (BufferedReader br = new BufferedReader(new FileReader("enrollments.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                model.addRow(new Object[]{d[0], d[1], d[2], ""});
            }
        } catch (IOException ignored) {}
    }

    private void saveGrades() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("grades.txt"))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(
                        model.getValueAt(i,0) + "," +
                        model.getValueAt(i,1) + "," +
                        model.getValueAt(i,2) + "," +
                        model.getValueAt(i,3)
                );
            }
        } catch (IOException ignored) {}
    }
}
