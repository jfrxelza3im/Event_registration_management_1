package SubFrames;

import Application_Gui.EventFrame;
import Application_Gui.OrganizerFrame;
import Application_Gui.RoomFrame;
import Classes.Event;
import Classes.Organizer;
import Classes.Room;

import javax.swing.*;
import java.time.LocalDate;

public class Schedule_Event extends JFrame {

    // 1. These variables MUST exactly match the "Field Name" in your UI Designer
    private JPanel mainPanel;
    private JTextField txtCode;
    private JTextField txtTitle;
    private JTextField txtDate;
    private JTextField txtStartHour;
    private JTextField txtEndHour;
    private JSpinner spinMaxParticipants;
    private JComboBox<String> cmbRoom;
    private JComboBox<String> cmbOrganizer;
    private JButton btnSchedule;

    public Schedule_Event(JTable eventTable) {

        setContentPane(mainPanel);
        setTitle("Schedule Event");
        setSize(500, 450); // Made it slightly larger to fit your new fields
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        for (Room r : RoomFrame.Rooms_List) {
            cmbRoom.addItem((String) r.getRoomNumber());
        }

        for (Organizer o : OrganizerFrame.Organizers_List) {
            cmbOrganizer.addItem(o.getName());
        }

        btnSchedule.addActionListener(e -> {
            String code = txtCode.getText();
            String title = txtTitle.getText();
            LocalDate date = LocalDate.parse(txtDate.getText());

            if (code.isEmpty() || title.isEmpty() || date == null) {
                JOptionPane.showMessageDialog(this, "Please fill in the required text fields!");
                return;
            }

            try {
                int startH = Integer.parseInt(txtStartHour.getText());
                int endH = Integer.parseInt(txtEndHour.getText());

                // Get value from JSpinner instead of JTextField
                int maxP = (Integer) spinMaxParticipants.getValue();

                // Get selected items from the dropdowns
                String selectedRoom = cmbRoom.getSelectedItem() != null ? cmbRoom.getSelectedItem().toString() : "None";
                String selectedOrg = cmbOrganizer.getSelectedItem() != null ? cmbOrganizer.getSelectedItem().toString() : "None";


                 Event newEvent = new Event(code, title, date, startH, endH, maxP);


                EventFrame.Events_List.add(newEvent);
                EventFrame.loadEventsToTable(eventTable);

                JOptionPane.showMessageDialog(this, "Event Scheduled!");
                this.dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Start Hour and End Hour must be numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}