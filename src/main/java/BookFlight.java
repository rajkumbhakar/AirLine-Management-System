
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.ResultSet;
import java.util.LinkedHashSet;
import java.util.Random;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.toedter.calendar.JDateChooser;

public class BookFlight extends JFrame implements ActionListener {

    JTextField tfaadhar;

    JLabel tfname, tfnationality, tfaddress;
    JLabel labelgender, labelfname, labelfcode;

    JButton bookFlight, fetchButton, Flight;

    Choice source, destination;

    JDateChooser dcdate;

    BackgroundPanel background;

    Color navy = new Color(5, 43, 91);
    Color blue = new Color(15, 87, 165);
    Color sky = new Color(225, 240, 255);

    public BookFlight() {

        setTitle("Air India - Book Flight");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1300, 850);
        setLocationRelativeTo(null);

        background = new BackgroundPanel();
        background.setLayout(null);
        setContentPane(background);

        // Airline heading
        JLabel airline = new JLabel("AIR INDIA");
        airline.setBounds(70, 25, 300, 40);
        airline.setFont(new Font("Arial", Font.BOLD, 30));
        airline.setForeground(new Color(205, 25, 55));
        background.add(airline);

        JLabel heading = new JLabel("BOOK YOUR FLIGHT");
        heading.setBounds(70, 70, 650, 55);
        heading.setFont(new Font("Arial", Font.BOLD, 38));
        heading.setForeground(navy);
        background.add(heading);

        JLabel subtitle = new JLabel(
                "YOUR JOURNEY BEGINS HERE"
        );
        subtitle.setBounds(75, 125, 650, 30);
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(new Color(55, 75, 105));
        background.add(subtitle);

        // Form panel
        RoundedPanel formPanel = new RoundedPanel();
        formPanel.setBounds(55, 175, 720, 620);
        formPanel.setLayout(null);
        background.add(formPanel);

        JLabel formHeading = new JLabel(
                "PASSENGER & FLIGHT DETAILS"
        );
        formHeading.setBounds(35, 20, 650, 35);
        formHeading.setFont(new Font("Arial", Font.BOLD, 22));
        formHeading.setForeground(navy);
        formPanel.add(formHeading);

        addFormLabel(formPanel, "Aadhaar Number", 35, 80);

        tfaadhar = new JTextField();
        styleTextField(tfaadhar);
        tfaadhar.setBounds(235, 78, 240, 35);
        formPanel.add(tfaadhar);

        fetchButton = createButton("FETCH USER");
        fetchButton.setBounds(490, 78, 170, 35);
        fetchButton.addActionListener(this);
        formPanel.add(fetchButton);

        addFormLabel(formPanel, "Full Name", 35, 135);

        tfname = createValueLabel();
        tfname.setBounds(235, 135, 420, 30);
        formPanel.add(tfname);

        addFormLabel(formPanel, "Nationality", 35, 185);

        tfnationality = createValueLabel();
        tfnationality.setBounds(235, 185, 420, 30);
        formPanel.add(tfnationality);

        addFormLabel(formPanel, "Address", 35, 235);

        tfaddress = createValueLabel();
        tfaddress.setBounds(235, 235, 420, 30);
        formPanel.add(tfaddress);

        addFormLabel(formPanel, "Gender", 35, 285);

        labelgender = createValueLabel();
        labelgender.setBounds(235, 285, 420, 30);
        formPanel.add(labelgender);

        addFormLabel(formPanel, "Source", 35, 340);

        source = new Choice();
        source.setBounds(235, 340, 220, 32);
        source.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(source);

        addFormLabel(formPanel, "Destination", 35, 390);

        destination = new Choice();
        destination.setBounds(235, 390, 220, 32);
        destination.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(destination);

        Flight = createButton("FETCH FLIGHTS");
        Flight.setBounds(475, 390, 185, 35);
        Flight.addActionListener(this);
        formPanel.add(Flight);

        addFormLabel(formPanel, "Flight Name", 35, 440);

        labelfname = createValueLabel();
        labelfname.setBounds(235, 440, 420, 30);
        formPanel.add(labelfname);

        addFormLabel(formPanel, "Flight Code", 35, 490);

        labelfcode = createValueLabel();
        labelfcode.setBounds(235, 490, 420, 30);
        formPanel.add(labelfcode);

        addFormLabel(formPanel, "Date of Travel", 35, 540);

        dcdate = new JDateChooser();
        dcdate.setDateFormatString("yyyy-MM-dd");
        dcdate.setBounds(235, 540, 220, 35);
        dcdate.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(dcdate);

        bookFlight = createButton("BOOK FLIGHT");
        bookFlight.setBounds(235, 575, 300, 40);
        bookFlight.setFont(new Font("Arial", Font.BOLD, 17));
        bookFlight.addActionListener(this);
        formPanel.add(bookFlight);

        // Flight image
        ImageIcon original = new ImageIcon(
                "src/main/java/icons/details.jpg"
        );

        if (original.getIconWidth() > 0) {

            Image scaled = original.getImage().getScaledInstance(
                    420, 300, Image.SCALE_SMOOTH
            );

            JLabel imageLabel = new JLabel(
                    new ImageIcon(scaled)
            );

            imageLabel.setBounds(820, 280, 420, 300);
            background.add(imageLabel);
        }

        JLabel rightTitle = new JLabel(
                "FLY WITH CONFIDENCE"
        );
        rightTitle.setBounds(820, 210, 450, 40);
        rightTitle.setFont(new Font("Arial", Font.BOLD, 26));
        rightTitle.setForeground(navy);
        background.add(rightTitle);

        JLabel rightSubtitle = new JLabel(
                "Discover your next destination"
        );
        rightSubtitle.setBounds(820, 250, 450, 30);
        rightSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        rightSubtitle.setForeground(new Color(50, 70, 100));
        background.add(rightSubtitle);

        JLabel footer = new JLabel(
                "AIR INDIA  |  SAFE • COMFORTABLE • RELIABLE"
        );
        footer.setBounds(820, 620, 450, 35);
        footer.setFont(new Font("Arial", Font.BOLD, 15));
        footer.setForeground(navy);
        background.add(footer);

        loadCities();

        setVisible(true);
    }

    private void addFormLabel(
            JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 190, 30);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(navy);
        panel.add(label);
    }

    private JLabel createValueLabel() {

        JLabel label = new JLabel();
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(35, 55, 85));

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 16));

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(150, 175, 205), 1
                        ),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(navy);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);

        button.setBorder(
                new LineBorder(Color.WHITE, 1)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void loadCities() {

        try {

            conn c = new conn();

            ResultSet rs = c.s.executeQuery(
                    "SELECT source, destination FROM flight"
            );

            LinkedHashSet<String> sources =
                    new LinkedHashSet<>();

            LinkedHashSet<String> destinations =
                    new LinkedHashSet<>();

            while (rs.next()) {

                sources.add(rs.getString("source"));
                destinations.add(
                        rs.getString("destination")
                );
            }

            for (String city : sources) {
                source.add(city);
            }

            for (String city : destinations) {
                destination.add(city);
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load flight cities."
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        // Fetch passenger details
        if (ae.getSource() == fetchButton) {

            String aadhar = tfaadhar.getText().trim();

            if (aadhar.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter Aadhaar number."
                );

                return;
            }

            try {

                conn c = new conn();

                String query =
                        "SELECT * FROM passenger WHERE aadhar = '"
                                + aadhar + "'";

                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {

                    tfname.setText(
                            rs.getString("name")
                    );

                    tfnationality.setText(
                            rs.getString("nationality")
                    );

                    tfaddress.setText(
                            rs.getString("address")
                    );

                    labelgender.setText(
                            rs.getString("gender")
                    );

                    JOptionPane.showMessageDialog(
                            this,
                            "Passenger details fetched!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Passenger not found. Check Aadhaar number."
                    );
                }

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Error fetching passenger details."
                );
            }

            // Fetch flights
        } else if (ae.getSource() == Flight) {

            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();

            if (src == null || dest == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select source and destination."
                );

                return;
            }

            if (src.equals(dest)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Source and destination cannot be same."
                );

                return;
            }

            try {

                conn c = new conn();

                String query =
                        "SELECT * FROM flight WHERE source = '"
                                + src
                                + "' AND destination = '"
                                + dest + "'";

                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {

                    labelfname.setText(
                            rs.getString("f_name")
                    );

                    labelfcode.setText(
                            rs.getString("f_code")
                    );

                    JOptionPane.showMessageDialog(
                            this,
                            "Flight found!"
                    );

                } else {

                    labelfname.setText("");
                    labelfcode.setText("");

                    JOptionPane.showMessageDialog(
                            this,
                            "No flights found for this route."
                    );
                }

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Error fetching flight details."
                );
            }

            // Book flight
        } else if (ae.getSource() == bookFlight) {

            String aadhar = tfaadhar.getText().trim();
            String name = tfname.getText().trim();

            String nationality =
                    tfnationality.getText().trim();

            String flightname =
                    labelfname.getText().trim();

            String flightcode =
                    labelfcode.getText().trim();

            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();

            Date selectedDate = dcdate.getDate();

            if (aadhar.isEmpty() || name.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "First fetch passenger details."
                );

                return;
            }

            if (flightname.isEmpty() || flightcode.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "First fetch available flights."
                );

                return;
            }

            if (selectedDate == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select travel date."
                );

                return;
            }

            String ddate = new SimpleDateFormat(
                    "yyyy-MM-dd"
            ).format(selectedDate);

            String amount = "5000";

            Random random = new Random();

            String pnr = "PNR-" +
                    (100000 + random.nextInt(900000));

            String ticket = "TIC-" +
                    (100000 + random.nextInt(900000));

            Runnable doBooking = () -> {

                try {

                    conn c = new conn();

                    String query =
                            "INSERT INTO reservation VALUES ('"
                                    + pnr + "', '"
                                    + ticket + "', '"
                                    + aadhar + "', '"
                                    + name + "', '"
                                    + nationality + "', '"
                                    + flightname + "', '"
                                    + flightcode + "', '"
                                    + src + "', '"
                                    + dest + "', '"
                                    + ddate + "')";

                    c.s.executeUpdate(query);

                    // Booking confirmation popup
                    JOptionPane.showMessageDialog(
                            this,

                            "YOUR TICKET HAS BEEN BOOKED SUCCESSFULLY!\n\n"
                                    + "------------------------------\n"
                                    + "       BOOKING DETAILS\n"
                                    + "------------------------------\n\n"
                                    + "Passenger Name : " + name + "\n"
                                    + "Flight Name    : " + flightname + "\n"
                                    + "Flight Code    : " + flightcode + "\n"
                                    + "From           : " + src + "\n"
                                    + "To             : " + dest + "\n"
                                    + "Travel Date    : " + ddate + "\n\n"
                                    + "YOUR PNR NUMBER:\n"
                                    + pnr + "\n\n"
                                    + "Please save your PNR for future reference.",

                            "AIR INDIA - BOOKING CONFIRMED",

                            JOptionPane.INFORMATION_MESSAGE
                    );

                    dispose();

                } catch (Exception e) {

                    e.printStackTrace();

                    JOptionPane.showMessageDialog(
                            this,
                            "Booking failed. Please check reservation table."
                    );
                }
            };

            new Payment(amount, doBooking);
        }
    }

    // Background with blue sky and navy waves
    class BackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int w = getWidth();
            int h = getHeight();

            GradientPaint gradient = new GradientPaint(
                    0, 0,
                    new Color(75, 155, 235),
                    0, h,
                    new Color(185, 220, 255)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, w, h);

            // Soft clouds
            g2.setColor(
                    new Color(255, 255, 255, 75)
            );

            for (int i = 0; i < 7; i++) {

                g2.fillOval(
                        i * 210 - 80,
                        150 + (i % 3) * 70,
                        260,
                        65
                );
            }

            // Navy wave
            Path2D wave = new Path2D.Double();

            wave.moveTo(0, h - 95);

            wave.curveTo(
                    w * 0.25, h - 160,
                    w * 0.55, h - 50,
                    w, h - 120
            );

            wave.lineTo(w, h);
            wave.lineTo(0, h);
            wave.closePath();

            g2.setColor(navy);
            g2.fill(wave);

            // Blue upper wave
            Path2D wave2 = new Path2D.Double();

            wave2.moveTo(0, h - 115);

            wave2.curveTo(
                    w * 0.25, h - 180,
                    w * 0.55, h - 70,
                    w, h - 140
            );

            wave2.lineTo(w, h - 115);

            wave2.curveTo(
                    w * 0.55, h - 45,
                    w * 0.25, h - 155,
                    0, h - 90
            );

            wave2.closePath();

            g2.setColor(
                    new Color(40, 125, 205)
            );

            g2.fill(wave2);

            g2.dispose();
        }
    }

    // Rounded form panel
    class RoundedPanel extends JPanel {

        RoundedPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    new Color(205, 230, 255, 242)
            );

            g2.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    30, 30
            );

            g2.setColor(
                    new Color(255, 255, 255, 245)
            );

            g2.setStroke(
                    new BasicStroke(2)
            );

            g2.drawRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 1,
                    30, 30
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new BookFlight()
        );
    }
}
