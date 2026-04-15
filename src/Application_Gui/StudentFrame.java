package Application_Gui;
import Classes.Student;
import SubFrames.add_student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.awt.*;

public class StudentFrame extends JFrame {
    private JPanel mainPanel;
    private JButton btnAddStudent;
    private JButton btnClose;
    private JTable studentTable;

    public static ArrayList<Student> Students_List = new ArrayList<>();

    public StudentFrame() {


        String[] columns = {"ID", "Name", "Email", "Level", "Department"};
        if (studentTable == null) {
            studentTable = new JTable();
        }
        studentTable.setModel(new DefaultTableModel(columns, 0));

        JScrollPane scrollPane = new JScrollPane(studentTable);

        if (mainPanel == null) {
            mainPanel = new JPanel(new BorderLayout());
            mainPanel.add(scrollPane, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel();

            btnAddStudent = new JButton("Add Student");
            JButton btnClose = new JButton("Close");
            JButton btnRefresh = new JButton("Refresh");

            buttonPanel.add(btnAddStudent);
            buttonPanel.add(btnClose);
            buttonPanel.add(btnRefresh);
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            btnClose.addActionListener(e -> this.dispose());
            btnRefresh.addActionListener(e -> {
                loadStudentsToTable(studentTable);
            });

        }

        setContentPane(mainPanel);
        setTitle("Manage Students");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        loadStudentsToTable(studentTable);

        btnAddStudent.addActionListener(e -> {
            new add_student(studentTable).setVisible(true);
        });

    }

    public static void loadStudentsToTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing rows

        for (Student s : Students_List) {
            Object[] row = {
                    s.getId(),
                    s.getName(),
                    s.getEmail(),
                    s.level,
                    s.department
            };
            model.addRow(row);
        }
    }
}