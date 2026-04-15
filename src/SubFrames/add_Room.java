package SubFrames;

import Application_Gui.RoomFrame;
import Classes.Room;

import javax.swing.*;
import java.awt.*;

public class add_Room extends JFrame {

    private JButton addRoomButton;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;

    public add_Room(JTable roomTable) {
        setTitle("Add Room");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

         setLayout(new GridLayout(4, 2, 5, 5));

        // Row 1: Room Number
        add(new JLabel("Room Number:"));
        textField1 = new JTextField();
        add(textField1);

        // Row 2: Building
        add(new JLabel("Building:"));
        textField2 = new JTextField();
        add(textField2);

         add(new JLabel("Capacity:"));
        textField3 = new JTextField();
        add(textField3);

        // Row 4: Button
        add(new JLabel("")); // Empty label for grid spacing
        addRoomButton = new JButton("Save Room");
        add(addRoomButton);

        // Save Action Logic
        addRoomButton.addActionListener(e -> {
            // Read data from the fields
            String roomNum = textField1.getText();
            String building = textField2.getText();
            int capacity = Integer.parseInt(textField3.getText());

            // Prevent saving blank fields
            if (roomNum.isEmpty() || building.isEmpty() || capacity == 0) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!");
                return;
            }

            Room newRoom = new Room(roomNum, building, capacity);
            RoomFrame.Rooms_List.add(newRoom);

            RoomFrame.loadRoomsToTable(roomTable);

            JOptionPane.showMessageDialog(this, "Room added!");
            this.dispose();
        });
    }
}