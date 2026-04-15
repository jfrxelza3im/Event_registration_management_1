package Application_Gui;

import Classes.Equipment;
import SubFrames.add_equipment2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class EquipmentFrame extends JFrame {

    public static EquipmentFrame instance;

    public static ArrayList<Equipment> Equipment_List = new ArrayList<>();

    private JPanel main_panel;
    private JList<String> equipmentListDisplay;
    private JButton btnAddEquipment;

    public EquipmentFrame() {
        instance = this;
        setTitle("Manage Equipment");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        btnAddEquipment = new JButton("Add Equipment");
        JButton btnClose = new JButton("Close");
        JButton btnRefresh = new JButton("Refresh");

        JPanel topPanel = new JPanel();
        topPanel.add(btnAddEquipment);
        topPanel.add(btnClose);
        topPanel.add(btnRefresh);

        JScrollPane scrollPane = new JScrollPane(equipmentListDisplay);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        btnAddEquipment.addActionListener(e -> {
            new add_equipment2().setVisible(true);
        });
        btnClose.addActionListener(e -> this.dispose());
        btnRefresh.addActionListener(e -> {
            loadEquipmentToList();
        });
        btnRefresh.addActionListener(e -> {
            loadEquipmentToList();
        });

        loadEquipmentToList();
    }

    public void loadEquipmentToList() {
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Equipment eq : Equipment_List) {
            String display = "ID: " + eq.equipmentId + " | Name: " + eq.name + " | Qty: " + eq.quantityAvailable;
            model.addElement(display);
        }
        equipmentListDisplay.setModel(model);
    }


}
