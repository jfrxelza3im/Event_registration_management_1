package SubFrames;

import Application_Gui.EquipmentFrame;
import Classes.Equipment;

import javax.swing.*;
import java.awt.*;

// Note: Ensure your actual file name in the project explorer is exactly Add_Equipment.java
public class add_equipment2 extends JFrame {

    private JTextField txtName;
    private JTextField txtQuantity;
    private JButton btnSave;

    public add_equipment2() {
        setTitle("Add Equipment");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel(" Equipment Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel(" Quantity Available:"));
        txtQuantity = new JTextField();
        add(txtQuantity);


        btnSave = new JButton("Save Equipment");
        add(new JLabel("")); // Empty placeholder
        add(btnSave);


        btnSave.addActionListener(e -> saveEquipment());
    }

    private void saveEquipment() {
        String name = txtName.getText().trim();
        String qtyStr = txtQuantity.getText().trim();

        // Validation
        if (name.isEmpty() || qtyStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int qty = Integer.parseInt(qtyStr);
            int id = EquipmentFrame.Equipment_List.size() + 1; // Auto-generate ID

            Equipment newEq = new Equipment(id, name, qty);
            EquipmentFrame.Equipment_List.add(newEq);

            if (EquipmentFrame.instance != null) {
                EquipmentFrame.instance.loadEquipmentToList();
            }

            JOptionPane.showMessageDialog(this, "Equipment added successfully!");
            this.dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}