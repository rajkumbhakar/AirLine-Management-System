
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Random;

public class Cancel extends JFrame implements ActionListener {

    JTextField tfpnr;

    JLabel tfname;
    JLabel cancellationno;
    JLabel lblfcode;
    JLabel lbldateoftravel;

    JButton fetchButton;
    JButton cancelButton;

    private final Color navy = new Color(8, 43, 88);
    private final Color red = new Color(220, 30, 55);
    private final Color lightBg = new Color(240, 246, 253);

    public Cancel() {

        setTitle("Air India - Ticket Cancellation");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(lightBg);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setPreferredSize(new Dimension(1000, 100));
        header.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(navy);

        JLabel heading = new JLabel("TICKET CANCELLATION");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "AIR INDIA  |  CANCEL YOUR BOOKING"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(210, 225, 245));

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel brand = new JLabel("AIR INDIA");
        brand.setFont(new Font("Arial", Font.BOLD, 24));
        brand.setForeground(new Color(255, 90, 60));

        header.add(brand, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(25, 20));
        mainPanel.setBackground(lightBg);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // ================= LEFT PANEL =================

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 230, 240)
                ),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel searchHeading = new JLabel("Find Your Booking");
        searchHeading.setFont(
                new Font("Arial", Font.BOLD, 22)
        );
        searchHeading.setForeground(navy);

        JLabel searchSub = new JLabel(
                "Enter your PNR number to view ticket details"
        );
        searchSub.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );
        searchSub.setForeground(Color.GRAY);

        leftPanel.add(searchHeading);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(searchSub);
        leftPanel.add(Box.createVerticalStrut(25));

        // PNR Search
        JLabel pnrLabel = new JLabel("PNR Number");
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 15));
        pnrLabel.setForeground(navy);

        tfpnr = new JTextField();
        tfpnr.setFont(new Font("Arial", Font.PLAIN, 15));
        tfpnr.setMaximumSize(new Dimension(500, 40));
        tfpnr.setPreferredSize(new Dimension(400, 40));
        tfpnr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 205, 220)
                ),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        fetchButton = new JButton("SHOW DETAILS");
        styleButton(fetchButton, navy);
        fetchButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        fetchButton.addActionListener(this);

        leftPanel.add(pnrLabel);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(tfpnr);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(fetchButton);
        leftPanel.add(Box.createVerticalStrut(25));

        // Details heading
        JLabel detailsHeading = new JLabel("Booking Details");
        detailsHeading.setFont(
                new Font("Arial", Font.BOLD, 20)
        );
        detailsHeading.setForeground(navy);

        leftPanel.add(detailsHeading);
        leftPanel.add(Box.createVerticalStrut(20));

        // Passenger name
        tfname = new JLabel("—");
        addDetailRow(leftPanel, "Passenger Name", tfname);

        // Cancellation number
        cancellationno = new JLabel(
                String.valueOf(new Random().nextInt(900000) + 100000)
        );
        addDetailRow(leftPanel, "Cancellation No.", cancellationno);

        // Flight code
        lblfcode = new JLabel("—");
        addDetailRow(leftPanel, "Flight Code", lblfcode);

        // Date
        lbldateoftravel = new JLabel("—");
        addDetailRow(leftPanel, "Date of Travel", lbldateoftravel);

        leftPanel.add(Box.createVerticalStrut(20));

        cancelButton = new JButton("CANCEL TICKET");
        styleButton(cancelButton, red);
        cancelButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        cancelButton.addActionListener(this);

        leftPanel.add(cancelButton);

        // ================= RIGHT PANEL =================

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 230, 240)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel imageTitle = new JLabel(
                "Manage Your Journey",
                SwingConstants.CENTER
        );
        imageTitle.setFont(
                new Font("Arial", Font.BOLD, 22)
        );
        imageTitle.setForeground(navy);

        JLabel imageSubtitle = new JLabel(
                "Your travel plans, made simple",
                SwingConstants.CENTER
        );
        imageSubtitle.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );
        imageSubtitle.setForeground(Color.GRAY);

        JPanel imageHeadingPanel = new JPanel();
        imageHeadingPanel.setLayout(
                new BoxLayout(imageHeadingPanel, BoxLayout.Y_AXIS)
        );
        imageHeadingPanel.setBackground(Color.WHITE);

        imageHeadingPanel.add(imageTitle);
        imageHeadingPanel.add(Box.createVerticalStrut(8));
        imageHeadingPanel.add(imageSubtitle);

        rightPanel.add(imageHeadingPanel, BorderLayout.NORTH);

        // Cancellation image
        ImageIcon icon = new ImageIcon(
                "src/main/java/icons/cancel.jpg"
        );

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        if (icon.getIconWidth() > 0) {

            Image image = icon.getImage().getScaledInstance(
                    350,
                    350,
                    Image.SCALE_SMOOTH
            );

            imageLabel.setIcon(new ImageIcon(image));

        } else {
            imageLabel.setText("Ticket Cancellation");
            imageLabel.setFont(
                    new Font("Arial", Font.BOLD, 20)
            );
            imageLabel.setForeground(red);
        }

        rightPanel.add(imageLabel, BorderLayout.CENTER);

        JLabel warning = new JLabel(
                "<html><center>Cancellation is subject to<br>"
                        + "the applicable airline policy.</center></html>",
                SwingConstants.CENTER
        );

        warning.setFont(new Font("Arial", Font.PLAIN, 14));
        warning.setForeground(Color.GRAY);

        rightPanel.add(warning, BorderLayout.SOUTH);

        mainPanel.add(leftPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        rightPanel.setPreferredSize(new Dimension(400, 450));

        add(mainPanel, BorderLayout.CENTER);

        // ================= FOOTER =================

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(navy);
        footer.setPreferredSize(new Dimension(1000, 45));
        footer.setBorder(
                BorderFactory.createEmptyBorder(10, 30, 10, 30)
        );

        JLabel footerText = new JLabel(
                "Air India Airline Reservation System"
        );
        footerText.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );
        footerText.setForeground(Color.WHITE);

        JLabel footerRight = new JLabel("Safe Journey!");
        footerRight.setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        footerRight.setForeground(Color.WHITE);

        footer.add(footerText, BorderLayout.WEST);
        footer.add(footerRight, BorderLayout.EAST);

        add(footer, BorderLayout.SOUTH);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    // ================= DETAIL ROW =================

    private void addDetailRow(
            JPanel panel,
            String labelText,
            JLabel valueLabel
    ) {

        JPanel row = new JPanel(new BorderLayout(15, 5));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(600, 45));
        row.setPreferredSize(new Dimension(500, 45));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setForeground(new Color(70, 85, 105));

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );
        valueLabel.setForeground(navy);

        row.add(label, BorderLayout.WEST);
        row.add(valueLabel, BorderLayout.CENTER);

        panel.add(row);
        panel.add(Box.createVerticalStrut(8));
    }

    // ================= BUTTON STYLE =================

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 40));
        button.setMaximumSize(new Dimension(500, 40));
    }

    // ================= ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == fetchButton) {

            String pnr = tfpnr.getText().trim();

            if (pnr.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter your PNR number."
                );
                return;
            }

            try {

                conn c = new conn();

                String query =
                        "SELECT * FROM reservation WHERE PNR = '"
                                + pnr + "'";

                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {

                    tfname.setText(rs.getString("name"));
                    lblfcode.setText(rs.getString("flightcode"));
                    lbldateoftravel.setText(rs.getString("ddate"));

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter correct PNR number."
                    );

                    tfname.setText("—");
                    lblfcode.setText("—");
                    lbldateoftravel.setText("—");
                }

            } catch (Exception e) {
                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to fetch booking details."
                );
            }

        } else if (ae.getSource() == cancelButton) {

            String name = tfname.getText();
            String pnr = tfpnr.getText().trim();
            String cancelno = cancellationno.getText();
            String fcode = lblfcode.getText();
            String date = lbldateoftravel.getText();

            if (pnr.isEmpty()
                    || name.equals("—")
                    || fcode.equals("—")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fetch valid booking details first."
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this ticket?",
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            try {

                conn c = new conn();

                String query =
                        "INSERT INTO cancel VALUES('"
                                + pnr + "', '"
                                + name + "', '"
                                + cancelno + "', '"
                                + fcode + "', '"
                                + date + "')";

                c.s.executeUpdate(query);

                c.s.executeUpdate(
                        "DELETE FROM reservation WHERE PNR = '"
                                + pnr + "'"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Ticket Cancelled Successfully!\n"
                                + "Cancellation No: " + cancelno
                );

                dispose();

            } catch (Exception e) {
                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Cancellation failed. Please check database."
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Cancel());
    }
}
