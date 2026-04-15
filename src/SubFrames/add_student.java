package SubFrames;

import Application_Gui.StudentFrame;
import Classes.Student;

import javax.swing.*;


public class add_student extends JFrame {
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JButton addStudentButton;
    private JPanel mainPanel;


    public add_student(JTable table) {

        setContentPane(mainPanel);
        setTitle("Add Student");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        addStudentButton.addActionListener(e -> {
            String name = textField1.getText();
            String email = textField2.getText();
            String level = textField3.getText();
            String dept = textField4.getText();

            // 2. Simple validation
            if (name.isEmpty() || email.isEmpty() || level.isEmpty() || dept.isEmpty()) {
                System.out.println("Please fill all fields!");
                return;
            }

            int id = StudentFrame.Students_List.size() + 1;

            Student s = new Student(id, name, email, level, dept);

            StudentFrame.Students_List.add(s);

            System.out.println("Student Added successfully");


        });
    }
}
