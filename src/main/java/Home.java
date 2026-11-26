
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {

    BackgroundPanel background;

    JButton bookTicket;
    JButton journeyDetails;
    JButton passengerDetails;
    JButton flightInformation;
    JButton ticketCancel;

    public Home() {

        setTitle("Airline Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= HOME BACKGROUND =================

        ImageIcon icon = new ImageIcon(
                "src/main/java/icons/home.jpg"
        );

        background = new BackgroundPanel(icon.getImage());
        background.setLayout(null);

        // ================= HOME BUTTONS =================

        bookTicket = createButton("Book Ticket");
        journeyDetails = createButton("Journey Details");
        passengerDetails = createButton("Passenger Details");
        flightInformation = createButton("Flight Information");
        ticketCancel = createButton("Ticket Cancel");

        background.add(bookTicket);
        background.add(journeyDetails);
        background.add(passengerDetails);
        background.add(flightInformation);
        background.add(ticketCancel);

        // ================= SET BACKGROUND =================

        setContentPane(background);

        // ================= MENU BAR =================

        JMenuBar menuBar = new JMenuBar();

        // Details Menu
        JMenu details = new JMenu("Details");
        menuBar.add(details);

        addMenuItem(details, "Flight Details");
        addMenuItem(details, "Add Customer Details");
        addMenuItem(details, "Book Flight");
        addMenuItem(details, "Journey Details");
        addMenuItem(details, "Ticket Cancel");
        addMenuItem(details, "Find PNR");

        // Ticket Menu
        JMenu ticket = new JMenu("Ticket");
        menuBar.add(ticket);

        addMenuItem(ticket, "Boarding Pass");

        setJMenuBar(menuBar);

        // ================= WINDOW =================

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);

        updateButtonPositions();

        // Resize hone par buttons ki position update hogi
        background.addComponentListener(new ComponentAdapter() {

            @Override
            public void componentResized(ComponentEvent e) {
                updateButtonPositions();
            }
        });
    }

    // ================= CREATE BUTTON =================

    private JButton createButton(String command) {

        JButton button = new JButton();

        button.setActionCommand(command);

        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setToolTipText(command);

        button.addActionListener(this);

        return button;
    }

    // ================= MENU ITEM =================

    private void addMenuItem(JMenu menu, String text) {

        JMenuItem item = new JMenuItem(text);

        item.addActionListener(this);

        menu.add(item);
    }

    // ================= BUTTON POSITIONS =================

    private void updateButtonPositions() {

        int width = background.getWidth();
        int height = background.getHeight();

        if (width <= 0 || height <= 0) {
            return;
        }

        int buttonY = (int) (height * 0.84);
        int buttonHeight = (int) (height * 0.14);
        int buttonWidth = width / 5;

        bookTicket.setBounds(
                0,
                buttonY,
                buttonWidth,
                buttonHeight
        );

        journeyDetails.setBounds(
                buttonWidth,
                buttonY,
                buttonWidth,
                buttonHeight
        );

        passengerDetails.setBounds(
                buttonWidth * 2,
                buttonY,
                buttonWidth,
                buttonHeight
        );

        flightInformation.setBounds(
                buttonWidth * 3,
                buttonY,
                buttonWidth,
                buttonHeight
        );

        ticketCancel.setBounds(
                buttonWidth * 4,
                buttonY,
                width - (buttonWidth * 4),
                buttonHeight
        );

        background.repaint();
    }

    // ================= ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        String text = ae.getActionCommand();

        // Book Ticket
        if (text.equals("Book Ticket")
                || text.equals("Book Flight")) {

            new BookFlight();
        }

        // Journey Details
        else if (text.equals("Journey Details")
                || text.equals("Manage Booking")) {

            new JourneyDetails();
        }

        // Passenger Details
        else if (text.equals("Passenger Details")
                || text.equals("Add Customer Details")) {

            new AddCustomer();
        }

        // Flight Information
        else if (text.equals("Flight Information")
                || text.equals("Flight Details")) {

            new FlightInfo();
        }

        // Ticket Cancel
        else if (text.equals("Ticket Cancel")
                || text.equals("Cancel Ticket")
                || text.equals("Ticket Details")) {

            new Cancel();
        }

        // Find PNR
        else if (text.equals("Find PNR")) {

            new FindPNR(this);

            // Home ko hide nahi karna
        }

        // Boarding Pass
        else if (text.equals("Boarding Pass")) {

            new BoardingPass();
        }
    }

    // ================= BACKGROUND PANEL =================

    class BackgroundPanel extends JPanel {

        Image image;

        BackgroundPanel(Image image) {
            this.image = image;
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (image != null) {

                g.drawImage(
                        image,
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        this
                );
            }
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Home());
    }
}
