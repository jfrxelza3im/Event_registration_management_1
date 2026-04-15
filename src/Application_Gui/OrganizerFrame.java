package Application_Gui;

import Classes.Organizer;
import SubFrames.add_organzier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class OrganizerFrame extends JFrame {

    private JPanel mainPanel;
    private JButton btnAddOrganizer;
    private JButton btnClose;
    private JButton btnRefresh;
    private JTable organizerTable;

    public static ArrayList<Organizer> Organizers_List = new ArrayList<>();

    public OrganizerFrame() {
        mainPanel = new JPanel(new BorderLayout());

        String[] columns = {"Name", "Email", "Club Name"};
        organizerTable = new JTable(new DefaultTableModel(columns, 0));

        JScrollPane scrollPane = new JScrollPane(organizerTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        btnAddOrganizer = new JButton("Add Organizer");
        JButton btnClose = new JButton("Close");
        JButton btnRefresh = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAddOrganizer);
        buttonPanel.add(btnClose);
        buttonPanel.add(btnRefresh);
        mainPanel.add(buttonPanel , BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setTitle("Manage Organizers");
        setSize(600, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        loadOrganizersToTable(organizerTable);

        btnAddOrganizer.addActionListener(e -> {
            add_organzier.add_organizer subFrame = new add_organzier.add_organizer(organizerTable);
            subFrame.setLocationRelativeTo(this);
            subFrame.setVisible(true);
        });
        btnClose.addActionListener(e -> this.dispose());
        btnRefresh.addActionListener(e -> {
            loadOrganizersToTable(organizerTable);
        });
    }


    public static void loadOrganizersToTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing

        for (Organizer o : OrganizerFrame.Organizers_List) {
            Object[] row = {
                    o.getName(),
                    o.getEmail(),
                    o.clubName
            };
            model.addRow(row);
        }
    }
}
