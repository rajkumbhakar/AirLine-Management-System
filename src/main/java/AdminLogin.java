
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {

    JTextField tfusername;
    JPasswordField tfpassword;
    JButton login, back;

    Welcome welcome;

    Color navy = new Color(5, 35, 75);
    Color red = new Color(210, 25, 55);
    Color lightBlue = new Color(235, 243, 250);

    public AdminLogin(Welcome welcome) {

        this.welcome = welcome;

        setTitle("Airline Reservation System - Admin Login");
        setSize(850, 520);
        setLocationRelativeTo(null);

        // X click karne par Welcome wapas aayega
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                returnToWelcome();
            }
        });

        // Main background
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(lightBlue);
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        // Top header
        JPanel header = new JPanel();
        header.setBackground(navy);
        header.setBounds(0, 0, 850, 90);
        header.setLayout(null);
        mainPanel.add(header);

        JLabel title = new JLabel(
                "AIRLINE RESERVATION SYSTEM"
        );

        title.setBounds(35, 18, 600, 35);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title);

        JLabel subtitle = new JLabel(
                "ADMINISTRATOR PORTAL"
        );

        subtitle.setBounds(38, 53, 400, 20);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        header.add(subtitle);

        // Login card
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(null);

        card.setBounds(180, 125, 490, 320);

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 220, 230), 1
                )
        );

        mainPanel.add(card);

        // Admin heading
        JLabel heading = new JLabel("ADMIN LOGIN");

        heading.setBounds(50, 25, 390, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(navy);
        heading.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        card.add(heading);

        // Red line
        JPanel redLine = new JPanel();
        redLine.setBackground(red);
        redLine.setBounds(190, 70, 110, 4);
        card.add(redLine);

        // Username label
        JLabel lblusername = new JLabel("Admin Username");

        lblusername.setBounds(55, 105, 150, 25);
        lblusername.setFont(new Font("Arial", Font.BOLD, 15));
        lblusername.setForeground(navy);

        card.add(lblusername);

        // Username field
        tfusername = new JTextField();

        tfusername.setBounds(55, 135, 380, 38);
        tfusername.setFont(new Font("Arial", Font.PLAIN, 16));

        tfusername.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(190, 205, 220)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );

        card.add(tfusername);

        // Password label
        JLabel lblpassword = new JLabel("Password");

        lblpassword.setBounds(55, 185, 150, 25);
        lblpassword.setFont(new Font("Arial", Font.BOLD, 15));
        lblpassword.setForeground(navy);

        card.add(lblpassword);

        // Password field
        tfpassword = new JPasswordField();

        tfpassword.setBounds(55, 215, 380, 38);
        tfpassword.setFont(new Font("Arial", Font.PLAIN, 16));

        tfpassword.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(190, 205, 220)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );

        card.add(tfpassword);

        // Login button
        login = new JButton("LOGIN");

        login.setBounds(55, 270, 180, 35);
        styleButton(login, red);
        login.addActionListener(this);

        card.add(login);

        // Back button
        back = new JButton("BACK");

        back.setBounds(255, 270, 180, 35);
        styleButton(back, navy);
        back.addActionListener(this);

        card.add(back);

        // Footer
        JLabel footer = new JLabel(
                "Secure access for authorized administrators only"
        );

        footer.setBounds(180, 455, 490, 25);
        footer.setFont(new Font("Arial", Font.PLAIN, 13));
        footer.setForeground(navy);

        footer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        mainPanel.add(footer);

        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(new Font("Arial", Font.BOLD, 15));

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // Welcome screen par wapas jaane ka method
    private void returnToWelcome() {

        dispose();
        welcome.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login) {

            String username = tfusername.getText().trim();

            String password =
                    new String(tfpassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter username and password"
                );

                return;
            }

            try {

                conn c = new conn();

                String query =
                        "SELECT * FROM admin "
                                + "WHERE username=? AND password=?";

                PreparedStatement ps =
                        c.c.prepareStatement(query);

                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Admin Login Successful!"
                    );

                    // Home open hoga
                    new Home();

                    // Welcome aur Admin Login close
                    welcome.dispose();
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Admin Username or Password"
                    );
                }

                rs.close();
                ps.close();

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Database Error. Check admin table."
                );
            }

        } else if (e.getSource() == back) {

            returnToWelcome();
        }
    }
}
