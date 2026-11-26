
import javax.swing.*;
import java.awt.*;

public class Welcome extends JFrame {

    JButton login, signup, adminLogin;

    public Welcome() {

        setTitle("Airline Reservation System");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(null);
        setContentPane(background);

        JLabel airline = new JLabel("✈  AIR INDIA");
        airline.setBounds(60, 30, 250, 40);
        airline.setFont(new Font("Tahoma", Font.BOLD, 22));
        airline.setForeground(Color.WHITE);
        background.add(airline);

        JLabel heading = new JLabel("WELCOME");
        heading.setBounds(300, 130, 600, 70);
        heading.setFont(new Font("Tahoma", Font.BOLD, 48));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(heading);

        JLabel title = new JLabel("AIRLINE RESERVATION SYSTEM");
        title.setBounds(250, 205, 700, 50);
        title.setFont(new Font("Tahoma", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(title);

        JLabel subtitle = new JLabel(
                "Experience comfortable and convenient air travel"
        );
        subtitle.setBounds(250, 265, 700, 35);
        subtitle.setFont(new Font("Tahoma", Font.PLAIN, 18));
        subtitle.setForeground(Color.WHITE);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(subtitle);

        login = createButton("LOGIN");
        login.setBounds(250, 490, 200, 55);
        background.add(login);

        signup = createButton("SIGN UP");
        signup.setBounds(500, 490, 200, 55);
        background.add(signup);

        adminLogin = createButton("ADMIN LOGIN");
        adminLogin.setBounds(750, 490, 200, 55);
        background.add(adminLogin);

        // Login button
        login.addActionListener(e -> {
            new Login(this);
            setVisible(false);
        });

        // Signup button
        signup.addActionListener(e -> {
            new Signup(this);
            setVisible(false);
        });

        // Admin Login button
        adminLogin.addActionListener(e -> {
            new AdminLogin(this);
            setVisible(false);
        });

        JLabel footer = new JLabel(
                "YOUR JOURNEY  •  OUR PRIORITY"
        );
        footer.setBounds(350, 590, 500, 30);
        footer.setFont(new Font("Tahoma", Font.BOLD, 16));
        footer.setForeground(Color.WHITE);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(footer);

        setVisible(true);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Tahoma", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(8, 35, 75));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Background image
    class BackgroundPanel extends JPanel {

        Image backgroundImage;

        public BackgroundPanel() {

            ImageIcon icon = new ImageIcon(
                    "src/main/java/icons/front.jpg"
            );

            backgroundImage = icon.getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.drawImage(
                    backgroundImage,
                    0, 0,
                    getWidth(), getHeight(),
                    this
            );

            g2.setColor(new Color(0, 15, 40, 100));

            g2.fillRect(
                    0, 0,
                    getWidth(), getHeight()
            );

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Welcome());
    }
}
