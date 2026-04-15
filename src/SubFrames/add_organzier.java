package SubFrames;
import Application_Gui.OrganizerFrame;
import Classes.Organizer;

import javax.swing.*;
import java.awt.*;

public class add_organzier {
    private JTextField name_txt;
    private JButton addOrganizerButton;
    private JTextField email_txt;
    private JTextField clubName_txt;

    public static class add_organizer extends JFrame {

        // 1. DECLARE VARIABLES HERE (This fixes the red text fields)
        private JTextField nameField;
        private JTextField emailField;
        private JTextField clubField;
        private JTable parentTable;
        private JButton btnAdd;

        public add_organizer(JTable parentTable) {
            this.parentTable = parentTable;

            setTitle("Add a New Organizer");
            setSize(350, 250);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            // --- Hand-coded UI Layout ---
            JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Row 1: Name
            panel.add(new JLabel("Organizer Name:"));
            nameField = new JTextField();
            panel.add(nameField);

            // Row 2: Email
            panel.add(new JLabel("Organizer Email:"));
            emailField = new JTextField();
            panel.add(emailField);

            // Row 3: Club
            panel.add(new JLabel("Club Name:"));
            clubField = new JTextField();
            panel.add(clubField);

            // Row 4: Button
            btnAdd = new JButton("Add Organizer");
            panel.add(new JLabel("")); // Empty space to push button to the right side
            panel.add(btnAdd);

            add(panel);

            // Action for when the button is clicked
            btnAdd.addActionListener(e -> {
                String name = nameField.getText();
                String email = emailField.getText();
                String club = clubField.getText();

                // Check if fields are empty
                if (!name.isEmpty() && !email.isEmpty() && !club.isEmpty()) {

                    // 2. FIX CONSTRUCTOR: Generate a simple ID based on the current list size
                    int newId = OrganizerFrame.Organizers_List.size() + 1;

                    // Now we pass the 'newId' as the first parameter to match your Organizer class!
                    Organizer newOrganizer = new Organizer(newId, name, email, club);

                    // Add it to the static list in OrganizerFrame
                    OrganizerFrame.Organizers_List.add(newOrganizer);

                    // Refresh the table so it appears instantly
                    OrganizerFrame.loadOrganizersToTable(this.parentTable);

                    // Close this sub-window
                    dispose();

                } else {
                    // Show an error if they missed a field
                    JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
    }
}
