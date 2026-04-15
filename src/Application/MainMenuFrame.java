package Application;

import Application_Gui.*;

import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {

    // Class-level component declarations
    private JPanel mainPanel;
    private JButton manageStudentButton;
    private JButton manageOrganizersButton;
    private JButton manageEventsButton;
    private JButton manageRoomsButton;
    private JButton manageEquipmentButton;
    private JButton registerForEventButton;
    private JButton viewReportsButton;
    private JButton exitButton;
    private JTextField campusEventRegistrationSystemeTextField;

    public MainMenuFrame() {
        setTitle("Campus Event Registration System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Campus Event Registration System", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.setBackground(Color.GREEN);
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(3, 3, 15, 15));




        buttonsPanel.add(manageStudentButton);
        buttonsPanel.add(manageOrganizersButton);
        buttonsPanel.add(manageRoomsButton);

        buttonsPanel.add(manageEquipmentButton);
        buttonsPanel.add(manageEventsButton);
        buttonsPanel.add(registerForEventButton);

        buttonsPanel.add(viewReportsButton);
        buttonsPanel.add(new JLabel("")); // Empty placeholder cell to push Exit to the right
        buttonsPanel.add(exitButton);

        mainPanel.add(buttonsPanel, BorderLayout.CENTER);
        add(mainPanel);

         setupActionListeners();
    }

    private void setupActionListeners() {
        manageStudentButton.addActionListener(e -> {
            new StudentFrame().setVisible(true);
            //JOptionPane.showMessageDialog(this, "StudentFrame needs to be created.");
        });

        manageOrganizersButton.addActionListener(e -> {
            new OrganizerFrame().setVisible(true);
            //JOptionPane.showMessageDialog(this, "OrganizerFrame needs to be created.");
        });

        manageRoomsButton.addActionListener(e -> new RoomFrame().setVisible(true));
        manageEquipmentButton.addActionListener(e -> new EquipmentFrame().setVisible(true));
        manageEventsButton.addActionListener(e -> new EventFrame().setVisible(true));
        registerForEventButton.addActionListener(e -> new RegistrationFrame().setVisible(true));
        viewReportsButton.addActionListener(e -> new ReportFrame().setVisible(true));

        exitButton.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenuFrame().setVisible(true));
    }
}