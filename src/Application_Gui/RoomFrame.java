package Application_Gui;

import Classes.Room;
import SubFrames.add_Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class RoomFrame extends JFrame {
    public static RoomFrame instance;

    // Kept your original component names
    private JPanel main_panel;
    private JButton btnAddRoom;
    private JTable roomTable;

    // The central list to store all Room objects
    public static ArrayList<Room> Rooms_List = new ArrayList<>();

    public RoomFrame() {
        instance = this;
        setTitle("Manage Rooms");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); // Centers the window on screen

        // --- MANUAL LAYOUT CONSTRUCTION ---
        main_panel = new JPanel();
        main_panel.setLayout(new BorderLayout());

        // Top Panel for the button
        JPanel topPanel = new JPanel();
        btnAddRoom = new JButton("Add New Room");
        topPanel.add(btnAddRoom);
        main_panel.add(topPanel, BorderLayout.NORTH);

        // Center Panel for the Table (with ScrollPane to show columns)
        String[] columns = {"Room Number", "Building", "Capacity"};
        roomTable = new JTable(new DefaultTableModel(columns, 0));
        JScrollPane scrollPane = new JScrollPane(roomTable);
        main_panel.add(scrollPane, BorderLayout.CENTER);

        // Set the manually built panel as the main content
        setContentPane(main_panel);

        // Load initial data
        loadRoomsToTable(roomTable);

        // Action Listener to open the add room window
        btnAddRoom.addActionListener(e -> {
            add_Room subFrame = new add_Room(roomTable);
            subFrame.setLocationRelativeTo(this);
            subFrame.setVisible(true);
        });
    }

    public static void loadRoomsToTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing rows

        for (Room r : Rooms_List) {
            Object[] row = {
                    r.getRoomNumber(),
                    r.getBuilding(),
                    r.getCapacity()
            };
            model.addRow(row);
        }
    }
}