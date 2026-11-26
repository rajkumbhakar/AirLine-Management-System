
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FindPNR extends JFrame implements ActionListener {

    JTextField tfAadhar;
    JButton search, back;
    JTable table;
    JLabel status;

    Home home;

    Color navy = new Color(8, 39, 78);
    Color gold = new Color(255, 165, 0);
    Color lightBlue = new Color(240, 247, 253);
    Color textBlue = new Color(45, 75, 110);

    public FindPNR(Home home) {

        this.home = home;

        setTitle("Air India - Find Your PNR");
        setSize(1200, 760);
        setLocationRelativeTo(home);

        // Sirf FindPNR window close hogi
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightBlue);

        setContentPane(mainPanel);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setPreferredSize(new Dimension(1200, 125));

        JLabel heading = new JLabel("FIND YOUR PNR", JLabel.CENTER);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 34));

        JLabel subtitle = new JLabel(
                "AIRLINE RESERVATION SYSTEM",
                JLabel.CENTER
        );
        subtitle.setForeground(new Color(120, 190, 240));
        subtitle.setFont(new Font("Arial", Font.BOLD, 15));

        JPanel headerText = new JPanel();
        headerText.setBackground(navy);
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerText.add(Box.createVerticalGlue());
        headerText.add(heading);
        headerText.add(Box.createVerticalStrut(18));
        headerText.add(subtitle);
        headerText.add(Box.createVerticalGlue());

        header.add(headerText, BorderLayout.CENTER);

        // Gold line
        JPanel goldLine = new JPanel();
        goldLine.setBackground(gold);
        goldLine.setPreferredSize(new Dimension(1200, 6));

        JPanel headerContainer = new JPanel(new BorderLayout());
        headerContainer.add(header, BorderLayout.CENTER);
        headerContainer.add(goldLine, BorderLayout.SOUTH);

        mainPanel.add(headerContainer, BorderLayout.NORTH);

        // ================= CONTENT =================

        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setBackground(lightBlue);
        content.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 20, 35)
        );

        mainPanel.add(content, BorderLayout.CENTER);

        // ================= SEARCH PANEL =================

        JPanel searchPanel = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 18, 25
        ));

        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 240), 1
                )
        );

        JLabel lblAadhar = new JLabel("Enter Aadhaar Number");
        lblAadhar.setFont(new Font("Arial", Font.BOLD, 17));
        lblAadhar.setForeground(navy);

        tfAadhar = new JTextField(20);
        tfAadhar.setFont(new Font("Arial", Font.PLAIN, 17));
        tfAadhar.setPreferredSize(new Dimension(280, 42));

        search = new JButton("SEARCH PNR");
        search.setPreferredSize(new Dimension(175, 42));
        search.setBackground(navy);
        search.setForeground(Color.WHITE);
        search.setFont(new Font("Arial", Font.BOLD, 14));
        search.setFocusPainted(false);
        search.setBorderPainted(false);
        search.setCursor(new Cursor(Cursor.HAND_CURSOR));
        search.addActionListener(this);

        searchPanel.add(lblAadhar);
        searchPanel.add(tfAadhar);
        searchPanel.add(search);

        content.add(searchPanel, BorderLayout.NORTH);

        // ================= BOOKING DETAILS PANEL =================

        JPanel detailsPanel = new JPanel(new BorderLayout(0, 15));
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(
                BorderFactory.createEmptyBorder(22, 22, 15, 22)
        );

        JLabel detailsHeading = new JLabel("BOOKING INFORMATION");
        detailsHeading.setFont(new Font("Arial", Font.BOLD, 22));
        detailsHeading.setForeground(navy);

        detailsPanel.add(detailsHeading, BorderLayout.NORTH);

        // ================= TABLE =================

        table = new JTable();

        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(32);
        table.setForeground(navy);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(220, 230, 240));
        table.setSelectionBackground(new Color(210, 225, 245));
        table.setSelectionForeground(navy);

        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        table.setModel(new DefaultTableModel());

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(0, 40));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 240), 1
                )
        );

        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        content.add(detailsPanel, BorderLayout.CENTER);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(lightBlue);

        status = new JLabel(
                "Enter your Aadhaar number to view booking details."
        );

        status.setFont(new Font("Arial", Font.PLAIN, 14));
        status.setForeground(textBlue);

        back = new JButton("BACK TO HOME");
        back.setPreferredSize(new Dimension(210, 42));
        back.setBackground(navy);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Arial", Font.BOLD, 14));
        back.setFocusPainted(false);
        back.setBorderPainted(false);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);

        bottomPanel.add(status, BorderLayout.WEST);
        bottomPanel.add(back, BorderLayout.EAST);

        content.add(bottomPanel, BorderLayout.SOUTH);

        // ================= WINDOW =================

        setVisible(true);
    }

    // ================= ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == search) {

            String aadhar = tfAadhar.getText().trim();

            if (aadhar.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter Aadhaar Number"
                );

                return;
            }

            try {

                conn c = new conn();

                String query =
                        "SELECT PNR, ticket, name, flightname, " +
                                "flightcode, src, des, ddate " +
                                "FROM reservation WHERE aadhar = ?";

                try (PreparedStatement ps =
                             c.s.getConnection().prepareStatement(query)) {

                    ps.setString(1, aadhar);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.isBeforeFirst()) {

                            table.setModel(
                                    DbUtils.resultSetToTableModel(rs)
                            );

                            status.setText(
                                    "Booking details found."
                            );

                        } else {

                            table.setModel(new DefaultTableModel());

                            status.setText(
                                    "No booking found for this Aadhaar."
                            );

                            JOptionPane.showMessageDialog(
                                    this,
                                    "No booking found for this Aadhaar"
                            );
                        }
                    }
                }

                table.setRowHeight(32);

                table.getTableHeader().setFont(
                        new Font("Arial", Font.BOLD, 14)
                );

                table.getTableHeader().setBackground(navy);
                table.getTableHeader().setForeground(Color.WHITE);

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Error: " + e.getMessage()
                );
            }
        }

        // Back button
        else if (ae.getSource() == back) {

            dispose();

            if (home != null) {
                home.setVisible(true);
            }
        }
    }
}
