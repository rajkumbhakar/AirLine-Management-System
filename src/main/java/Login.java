
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton submit, close, reset;
    JTextField tfusername;
    JPasswordField tfpassword;

    Welcome welcome;

    Color navy = new Color(8, 39, 78);
    Color lightBlue = new Color(240, 247, 253);
    Color gold = new Color(255, 165, 0);

    public Login(Welcome welcome) {

        this.welcome = welcome;

        setTitle("Air India - User Login");
        setSize(650, 480);
        setLocationRelativeTo(null);

        // X click karne par Welcome screen wapas aayega
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                returnToWelcome();
            }
        });

        setLayout(new BorderLayout());

        getContentPane().setBackground(lightBlue);

        // ================= HEADER =================

        JPanel header = new JPanel();
        header.setLayout(new GridLayout(2, 1));
        header.setBackground(navy);
        header.setPreferredSize(new Dimension(650, 100));

        JLabel heading = new JLabel(
                "USER LOGIN",
                JLabel.CENTER
        );

        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
                "AIRLINE RESERVATION SYSTEM",
                JLabel.CENTER
        );

        subtitle.setForeground(new Color(120, 190, 240));
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));

        header.add(heading);
        header.add(subtitle);

        // Gold line
        JPanel goldLine = new JPanel();
        goldLine.setBackground(gold);
        goldLine.setPreferredSize(new Dimension(650, 5));

        JPanel headerContainer = new JPanel(
                new BorderLayout()
        );

        headerContainer.add(
                header,
                BorderLayout.CENTER
        );

        headerContainer.add(
                goldLine,
                BorderLayout.SOUTH
        );

        add(headerContainer, BorderLayout.NORTH);

        // ================= CENTER PANEL =================

        JPanel centerPanel = new JPanel(
                new GridBagLayout()
        );

        centerPanel.setBackground(lightBlue);

        JPanel formPanel = new JPanel(null);

        formPanel.setPreferredSize(
                new Dimension(500, 270)
        );

        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 240), 1
                )
        );

        centerPanel.add(formPanel);

        add(centerPanel, BorderLayout.CENTER);

        // ================= USERNAME =================

        JLabel lblusername = new JLabel("Username");

        lblusername.setBounds(40, 55, 120, 30);
        lblusername.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblusername.setForeground(navy);

        formPanel.add(lblusername);

        tfusername = new JTextField();

        tfusername.setBounds(170, 50, 285, 38);

        tfusername.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        tfusername.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 200, 225), 1
                )
        );

        formPanel.add(tfusername);

        // ================= PASSWORD =================

        JLabel lblpassword = new JLabel("Password");

        lblpassword.setBounds(40, 110, 120, 30);

        lblpassword.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblpassword.setForeground(navy);

        formPanel.add(lblpassword);

        tfpassword = new JPasswordField();

        tfpassword.setBounds(170, 105, 285, 38);

        tfpassword.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        tfpassword.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 200, 225), 1
                )
        );

        formPanel.add(tfpassword);

        // ================= RESET BUTTON =================

        reset = new JButton("RESET");

        reset.setBounds(35, 190, 130, 40);

        styleButton(reset);

        reset.addActionListener(this);

        formPanel.add(reset);

        // ================= LOGIN BUTTON =================

        submit = new JButton("LOGIN");

        submit.setBounds(185, 190, 130, 40);

        styleButton(submit);

        submit.addActionListener(this);

        formPanel.add(submit);

        // ================= CLOSE BUTTON =================

        close = new JButton("CLOSE");

        close.setBounds(335, 190, 130, 40);

        styleButton(close);

        close.addActionListener(this);

        formPanel.add(close);

        // ================= FOOTER =================

        JLabel footer = new JLabel(
                "Welcome to Airline Reservation System",
                JLabel.CENTER
        );

        footer.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        footer.setForeground(navy);

        footer.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 12, 0
                )
        );

        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= BUTTON STYLE =================

    private void styleButton(JButton button) {

        button.setBackground(navy);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // ================= RETURN TO WELCOME =================

    private void returnToWelcome() {

        dispose();

        if (welcome != null) {
            welcome.setVisible(true);
        }
    }

    // ================= ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        // ================= LOGIN =================

        if (ae.getSource() == submit) {

            String username = tfusername.getText().trim();

            String password = new String(
                    tfpassword.getPassword()
            );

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
                        "SELECT * FROM users "
                                + "WHERE username=? AND password=?";

                try (
                        PreparedStatement ps =
                                c.s.getConnection()
                                        .prepareStatement(query)
                ) {

                    ps.setString(1, username);
                    ps.setString(2, password);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Login Successful!"
                            );

                            // Home screen open hoga
                            new Home();

                            // Login aur Welcome close
                            dispose();

                            if (welcome != null) {
                                welcome.dispose();
                            }

                        } else {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Invalid username or password"
                            );
                        }
                    }
                }

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection error: "
                                + e.getMessage()
                );
            }
        }

        // ================= RESET =================

        else if (ae.getSource() == reset) {

            tfusername.setText("");
            tfpassword.setText("");
        }

        // ================= CLOSE =================

        else if (ae.getSource() == close) {

            returnToWelcome();
        }
    }
}
