package Application_Gui;

import Classes.Event;
import SubFrames.Schedule_Event;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class EventFrame extends JFrame {

    private JButton btnAddEvent;
    private JTable eventTable;

    public static ArrayList<Event> Events_List = new ArrayList<>();

    public EventFrame() {
        setTitle("Manage Events");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        // --- MANUAL LAYOUT CONSTRUCTION ---
        setLayout(new BorderLayout());

        // Top panel for button
        btnAddEvent = new JButton("Schedule New Event");
        add(btnAddEvent, BorderLayout.NORTH);

        // Center panel for Table
        String[] columns = {"Code", "Title", "Date", "Time", "Room", "Max Participants"};
        eventTable = new JTable(new DefaultTableModel(columns, 0));
        add(new JScrollPane(eventTable), BorderLayout.CENTER);

        // Load initial data
        loadEventsToTable(eventTable);

        // Open the Schedule Event window, passing the table so it can be refreshed
        btnAddEvent.addActionListener(e -> {
            Schedule_Event subFrame = new Schedule_Event(eventTable);
            subFrame.setLocationRelativeTo(this);
            subFrame.setVisible(true);
        });
    }

    public static void loadEventsToTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing rows

        for (Event ev : Events_List) {
            Object[] row = {
                    ev.getCode(),
                    ev.getTitle(),
                    ev.getDate(),
                    ev.getTime(),
                    ev.getRoom(),
                    ev.getMaxParticipants()
            };
            model.addRow(row);
        }
    }
}