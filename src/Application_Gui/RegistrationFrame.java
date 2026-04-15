package Application_Gui;

import Classes.Event;
import Classes.Registration;
import Classes.Student;

import javax.swing.*;
import java.time.LocalDate;

public class RegistrationFrame extends JFrame {

    private JPanel mainPanel;
    private JComboBox<String> comboStudents;
    private JComboBox<String> comboEvents;
    private JButton btnRegister;

    public RegistrationFrame() {
        setContentPane(mainPanel);
        setTitle("Register for Event");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        comboStudents.removeAllItems();
        comboEvents.removeAllItems();
        for (Student s : StudentFrame.Students_List) {
            comboStudents.addItem(s.getName());
        }

        for (Event e : EventFrame.Events_List) {
            comboEvents.addItem((String) e.getTitle());
        }

        btnRegister.addActionListener(e -> {
            if (comboStudents.getSelectedIndex() == -1 || comboEvents.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(this, "Please select both a student and an event!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int regId = ReportFrame.Registrations_List.size() + 1;
            int studentIndex = comboStudents.getSelectedIndex();
            Student actualStudent = StudentFrame.Students_List.get(studentIndex);

            int eventIndex = comboEvents.getSelectedIndex();
            Event actualEvent = EventFrame.Events_List.get(eventIndex);

            String todayDate = LocalDate.now().toString();

            Registration newRegistration = new Registration(regId, todayDate, "Confirmed", actualStudent, actualEvent);

            ReportFrame.Registrations_List.add(newRegistration);

            JOptionPane.showMessageDialog(this, "Successfully registered " + actualStudent.getName() + " for " + actualEvent.getTitle() + "!");
            this.dispose();
        });
    }
}