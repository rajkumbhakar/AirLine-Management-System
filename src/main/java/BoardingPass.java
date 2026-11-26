
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BoardingPass extends JFrame implements ActionListener {

    JTextField tfpnr;

    JLabel tfname, tfnationality, lblsrc, lbldest;
    JLabel labelfname, labelfcode, labeldate;

    JButton fetchButton;

    Color navy = new Color(5, 35, 75);
    Color red = new Color(210, 25, 55);
    Color lightBlue = new Color(235, 243, 250);

    public BoardingPass() {

        setTitle("Air India - Boarding Pass");
        setSize(1000, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(lightBlue);

        // Header
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(navy);
        header.setBounds(0, 0, 1000, 95);
        add(header);

        JLabel airline = new JLabel("AIR INDIA");
        airline.setBounds(35, 15, 400, 40);
        airline.setFont(new Font("Arial", Font.BOLD, 30));
        airline.setForeground(Color.WHITE);
        header.add(airline);

        JLabel subtitle = new JLabel("BOARDING PASS");
        subtitle.setBounds(38, 55, 350, 25);
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(new Color(220, 230, 245));
        header.add(subtitle);

        JPanel redLine = new JPanel();
        redLine.setBackground(red);
        redLine.setBounds(0, 91, 1000, 4);
        header.add(redLine);

        // PNR Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(null);
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBounds(35, 115, 930, 75);
        searchPanel.setBorder(BorderFactory.createLineBorder(
                new Color(210, 220, 230)));
        add(searchPanel);

        JLabel lblpnr = new JLabel("PNR NUMBER");
        lblpnr.setBounds(25, 23, 150, 25);
        lblpnr.setFont(new Font("Arial", Font.BOLD, 16));
        lblpnr.setForeground(navy);
        searchPanel.add(lblpnr);

        tfpnr = new JTextField();
        tfpnr.setBounds(180, 18, 250, 35);
        tfpnr.setFont(new Font("Arial", Font.PLAIN, 16));
        tfpnr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 195, 215)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        searchPanel.add(tfpnr);

        fetchButton = new JButton("SEARCH TICKET");
        fetchButton.setBounds(450, 18, 190, 35);
        styleButton(fetchButton, red);
        fetchButton.addActionListener(this);
        searchPanel.add(fetchButton);

        // Boarding Pass Card
        JPanel ticket = new JPanel();
        ticket.setLayout(null);
        ticket.setBackground(Color.WHITE);
        ticket.setBounds(35, 205, 930, 330);
        ticket.setBorder(BorderFactory.createLineBorder(
                new Color(190, 205, 220), 2));
        add(ticket);

        // Ticket heading
        JLabel ticketTitle = new JLabel("PASSENGER DETAILS");
        ticketTitle.setBounds(30, 20, 400, 30);
        ticketTitle.setFont(new Font("Arial", Font.BOLD, 21));
        ticketTitle.setForeground(navy);
        ticket.add(ticketTitle);

        JPanel line = new JPanel();
        line.setBackground(red);
        line.setBounds(30, 57, 150, 4);
        ticket.add(line);

        // Passenger Name
        addDetail(ticket, "PASSENGER NAME", 30, 85);
        tfname = addValue(ticket, 230, 85);

        // Nationality
        addDetail(ticket, "NATIONALITY", 30, 130);
        tfnationality = addValue(ticket, 230, 130);

        // Route section
        JPanel routePanel = new JPanel();
        routePanel.setLayout(null);
        routePanel.setBackground(lightBlue);
        routePanel.setBounds(30, 180, 550, 90);
        ticket.add(routePanel);

        JLabel lblsource = new JLabel("FROM");
        lblsource.setBounds(20, 12, 180, 20);
        lblsource.setFont(new Font("Arial", Font.BOLD, 13));
        lblsource.setForeground(navy);
        routePanel.add(lblsource);

        lblsrc = new JLabel("--------");
        lblsrc.setBounds(20, 38, 180, 30);
        lblsrc.setFont(new Font("Arial", Font.BOLD, 22));
        lblsrc.setForeground(navy);
        routePanel.add(lblsrc);

        JLabel arrow = new JLabel("✈");
        arrow.setBounds(235, 25, 60, 35);
        arrow.setFont(new Font("Arial", Font.BOLD, 28));
        arrow.setForeground(red);
        routePanel.add(arrow);

        JLabel lbldestination = new JLabel("TO");
        lbldestination.setBounds(350, 12, 180, 20);
        lbldestination.setFont(new Font("Arial", Font.BOLD, 13));
        lbldestination.setForeground(navy);
        routePanel.add(lbldestination);

        lbldest = new JLabel("--------");
        lbldest.setBounds(350, 38, 180, 30);
        lbldest.setFont(new Font("Arial", Font.BOLD, 22));
        lbldest.setForeground(navy);
        routePanel.add(lbldest);

        // Flight details
        addDetail(ticket, "FLIGHT NAME", 30, 285);
        labelfname = addValue(ticket, 170, 285);

        addDetail(ticket, "FLIGHT CODE", 390, 285);
        labelfcode = addValue(ticket, 530, 285);

        addDetail(ticket, "TRAVEL DATE", 650, 85);
        labeldate = addValue(ticket, 650, 115);

        // Air India image
        try {
            ImageIcon icon = new ImageIcon(
                    "C:/Users/Victous/IdeaProjects/AirlineManagementSystem/src/main/java/icons/airindia.png");

            Image scaled = icon.getImage().getScaledInstance(
                    220, 170, Image.SCALE_SMOOTH);

            JLabel image = new JLabel(new ImageIcon(scaled));
            image.setBounds(680, 175, 220, 170);
            ticket.add(image);

        } catch (Exception e) {
            JLabel logo = new JLabel("AIR INDIA");
            logo.setBounds(700, 220, 180, 40);
            logo.setFont(new Font("Arial", Font.BOLD, 24));
            logo.setForeground(red);
            ticket.add(logo);
        }

        // Footer
        JLabel footer = new JLabel(
                "PLEASE ARRIVE AT THE AIRPORT ON TIME");
        footer.setBounds(250, 545, 500, 25);
        footer.setFont(new Font("Arial", Font.BOLD, 14));
        footer.setForeground(navy);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        add(footer);

        setVisible(true);
    }

    private void addDetail(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 190, 25);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(90, 105, 125));
        panel.add(label);
    }

    private JLabel addValue(JPanel panel, int x, int y) {
        JLabel label = new JLabel("--------");
        label.setBounds(x, y, 200, 25);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(navy);
        panel.add(label);
        return label;
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String pnr = tfpnr.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your PNR number");
            return;
        }

        try {
            conn c = new conn();

            String query =
                    "SELECT * FROM reservation WHERE PNR = '" + pnr + "'";

            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {

                tfname.setText(rs.getString("name"));
                tfnationality.setText(rs.getString("nationality"));
                lblsrc.setText(rs.getString("src"));
                lbldest.setText(rs.getString("des"));
                labelfname.setText(rs.getString("flightname"));
                labelfcode.setText(rs.getString("flightcode"));
                labeldate.setText(rs.getString("ddate"));

            } else {
                JOptionPane.showMessageDialog(this,
                        "Please enter correct PNR");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Unable to fetch ticket details");
        }
    }

    public static void main(String[] args) {
        new BoardingPass();
    }
}
