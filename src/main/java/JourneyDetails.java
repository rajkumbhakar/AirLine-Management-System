
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class JourneyDetails extends JFrame implements ActionListener {

    JTable table;
    JTextField pnr;
    JButton show;

    JLabel resultLabel;

    Color navy = new Color(7, 42, 88);
    Color blue = new Color(24, 91, 155);
    Color skyBlue = new Color(105, 175, 230);
    Color orange = new Color(245, 155, 45);

    public JourneyDetails() {

        setTitle("Air India - Journey Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(navy);
        header.setPreferredSize(new Dimension(1100, 110));
        header.setLayout(new BorderLayout());

        JLabel heading = new JLabel("JOURNEY DETAILS", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "AIRLINE RESERVATION SYSTEM",
                SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.BOLD, 14));
        subtitle.setForeground(skyBlue);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.CENTER);

        // Orange bottom line
        JPanel accent = new JPanel();
        accent.setBackground(orange);
        accent.setPreferredSize(new Dimension(1100, 5));

        JPanel headerWrapper = new JPanel(new BorderLayout());
        headerWrapper.add(header, BorderLayout.CENTER);
        headerWrapper.add(accent, BorderLayout.SOUTH);

        add(headerWrapper, BorderLayout.NORTH);

        // Main background
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(240, 246, 252));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
                25, 35, 25, 35
        ));

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 15, 15
        ));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 240), 1
                ),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));

        JLabel lblpnr = new JLabel("Enter PNR Number");
        lblpnr.setFont(new Font("Arial", Font.BOLD, 17));
        lblpnr.setForeground(navy);

        pnr = new JTextField(18);
        pnr.setFont(new Font("Arial", Font.PLAIN, 16));
        pnr.setPreferredSize(new Dimension(230, 38));
        pnr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(skyBlue, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        show = new JButton("SHOW DETAILS");
        show.setFont(new Font("Arial", Font.BOLD, 14));
        show.setBackground(navy);
        show.setForeground(Color.WHITE);
        show.setFocusPainted(false);
        show.setCursor(new Cursor(Cursor.HAND_CURSOR));
        show.setPreferredSize(new Dimension(160, 38));
        show.addActionListener(this);

        searchPanel.add(lblpnr);
        searchPanel.add(pnr);
        searchPanel.add(show);

        // Table
        table = new JTable();
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.setForeground(new Color(35, 50, 70));
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(220, 230, 240));
        table.setSelectionBackground(new Color(190, 220, 245));
        table.setSelectionForeground(navy);
        table.setShowGrid(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Table header
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(0, 42));
        tableHeader.setReorderingAllowed(false);

        // Center cell text
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        table.setDefaultRenderer(
                Object.class, centerRenderer
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(210, 225, 240), 1
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Table title
        JLabel tableTitle = new JLabel("  BOOKING INFORMATION");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 18));
        tableTitle.setForeground(navy);
        tableTitle.setPreferredSize(new Dimension(0, 45));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(
                10, 10, 10, 10
        ));

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Result label
        resultLabel = new JLabel(
                "Enter your PNR number to view booking details."
        );
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        resultLabel.setForeground(blue);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(
                new Color(240, 246, 252)
        );
        bottomPanel.add(resultLabel, BorderLayout.WEST);

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String pnrNumber = pnr.getText().trim();

        if (pnrNumber.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your PNR number.",
                    "PNR Required",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            conn c = new conn();

            String query =
                    "SELECT * FROM reservation WHERE PNR = ?";

            PreparedStatement ps =
                    c.s.getConnection().prepareStatement(query);

            ps.setString(1, pnrNumber);

            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {

                table.setModel(new DefaultTableModel());

                resultLabel.setText("No booking found.");

                JOptionPane.showMessageDialog(
                        this,
                        "No Information Found",
                        "Booking Details",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                table.setModel(
                        DbUtils.resultSetToTableModel(rs)
                );

                resultLabel.setText(
                        "Booking details found for PNR: "
                                + pnrNumber
                );

                // Apply table styling after model update
                table.setRowHeight(35);
                table.getTableHeader().setBackground(navy);
                table.getTableHeader().setForeground(Color.WHITE);
                table.getTableHeader().setFont(
                        new Font("Arial", Font.BOLD, 14)
                );

                table.setAutoResizeMode(
                        JTable.AUTO_RESIZE_OFF
                );

            }

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to fetch booking details.\n"
                            + "Please check database connection.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new JourneyDetails()
        );
    }
}
