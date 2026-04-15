package Application_Gui;

import Classes.Registration;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ReportFrame extends JFrame {

    private JTable reportTable;
    private JPanel main_panel;

    public static ArrayList<Registration> Registrations_List = new ArrayList<>();

    public ReportFrame() {
        setTitle("View Reports");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(100, 100));

        JLabel lblTitle = new JLabel("All Event Registrations", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"Reg ID", "Student Name", "Event Title", "Date", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        reportTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(reportTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton btnRefresh = new JButton("Refresh");
        JButton btnClose = new JButton("Close");

        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnClose);
        add(bottomPanel, BorderLayout.SOUTH);

        btnClose.addActionListener(e -> this.dispose());
        btnRefresh.addActionListener(e -> {
            loadReportData(tableModel);
        });

        loadReportData(tableModel);
    }


    private void loadReportData(DefaultTableModel model) {
        model.setRowCount(0);

        for (Registration reg : Registrations_List) {
            model.addRow(new Object[]{
                    reg.getRegId(),
                    reg.getStudentName(),
                    reg.getEventTitle(),
                    reg.getDate(),
                    reg.getStatus()
            });
        }
    }
}