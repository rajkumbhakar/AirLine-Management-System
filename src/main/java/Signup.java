
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Signup extends JFrame implements ActionListener {

    JTextField tfname, tfusername;
    JPasswordField tfpassword, tfconfirm;
    JButton register, back;

    Welcome welcome;

    Color navy = new Color(10, 43, 83);
    Color airRed = new Color(205, 20, 60);
    Color orange = new Color(255, 105, 25);

    public Signup(Welcome welcome) {

        this.welcome = welcome;

        setTitle("Air India - Create Account");
        setSize(900, 700);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                returnToWelcome();
            }
        });

        BackgroundPanel panel = new BackgroundPanel();
        panel.setLayout(null);
        setContentPane(panel);

        // AIR INDIA heading
        JLabel airIndia = new JLabel("AIR INDIA");
        airIndia.setBounds(65, 25, 300, 50);
        airIndia.setFont(new Font("Arial", Font.BOLD, 30));
        airIndia.setForeground(airRed);
        panel.add(airIndia);

        // Main heading
        JLabel heading = new JLabel("CREATE ACCOUNT");
        heading.setBounds(65, 85, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(navy);
        panel.add(heading);

        // Subtitle
        JLabel subtitle = new JLabel(
                "Create your account to continue your journey"
        );
        subtitle.setBounds(70, 140, 500, 30);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(navy);
        panel.add(subtitle);

        // Full Name
        addLabel(panel, "Full Name", 75, 215);

        tfname = createTextField(250, 210);
        panel.add(tfname);

        // Username
        addLabel(panel, "Username", 75, 275);

        tfusername = createTextField(250, 270);
        panel.add(tfusername);

        // Password
        addLabel(panel, "Password", 75, 335);

        tfpassword = new JPasswordField();
        styleTextField(tfpassword);
        tfpassword.setBounds(250, 330, 350, 40);
        panel.add(tfpassword);

        // Confirm Password
        addLabel(panel, "Confirm Password", 75, 395);

        tfconfirm = new JPasswordField();
        styleTextField(tfconfirm);
        tfconfirm.setBounds(250, 390, 350, 40);
        panel.add(tfconfirm);

        // Create Account Button
        register = new JButton("CREATE ACCOUNT");
        register.setBounds(250, 470, 210, 48);
        styleButton(register);
        register.addActionListener(this);
        panel.add(register);

        // Back Button
        back = new JButton("BACK");
        back.setBounds(475, 470, 125, 48);
        styleButton(back);
        back.addActionListener(this);
        panel.add(back);

        // Passenger illustration
        PassengerIcon passenger = new PassengerIcon();
        passenger.setBounds(650, 200, 180, 310);
        passenger.setOpaque(false);
        panel.add(passenger);

        setVisible(true);
    }

    private void addLabel(
            JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 180, 35);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(navy);
        panel.add(label);
    }

    private JTextField createTextField(int x, int y) {

        JTextField field = new JTextField();

        styleTextField(field);

        field.setBounds(x, y, 350, 40);

        return field;
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);

        field.setBorder(
                BorderFactory.createLineBorder(
                        new Color(150, 180, 210), 1
                )
        );
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(navy);
        button.setForeground(Color.WHITE);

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

        if (e.getSource() == register) {

            String name = tfname.getText().trim();
            String username = tfusername.getText().trim();

            String password =
                    new String(tfpassword.getPassword());

            String confirm =
                    new String(tfconfirm.getPassword());

            // Empty fields check
            if (name.isEmpty() || username.isEmpty()
                    || password.isEmpty() || confirm.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields"
                );

                return;
            }

            // Password matching check
            if (!password.equals(confirm)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Passwords do not match"
                );

                return;
            }

            try {

                conn c = new conn();

                String query =
                        "INSERT INTO users "
                                + "(fullname, username, password) "
                                + "VALUES (?, ?, ?)";

                PreparedStatement ps =
                        c.s.getConnection().prepareStatement(query);

                ps.setString(1, name);
                ps.setString(2, username);
                ps.setString(3, password);

                ps.executeUpdate();

                ps.close();

                JOptionPane.showMessageDialog(
                        this,
                        "Signup Successful!"
                );

                // Same Welcome window show hoga
                returnToWelcome();

            } catch (SQLIntegrityConstraintViolationException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Username already exists!"
                );

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Signup failed: " + ex.getMessage()
                );
            }

        } else if (e.getSource() == back) {

            returnToWelcome();
        }
    }

    // Background panel
    class BackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            GradientPaint gradient = new GradientPaint(
                    0, 0,
                    new Color(225, 240, 255),
                    0, getHeight(),
                    new Color(145, 190, 235)
            );

            g2.setPaint(gradient);

            g2.fillRect(
                    0, 0,
                    getWidth(), getHeight()
            );

            // Orange bottom line
            g2.setColor(orange);

            g2.fillRect(
                    0, getHeight() - 8,
                    getWidth(), 8
            );

            g2.dispose();
        }
    }

    // Passenger illustration
    class PassengerIcon extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            // Illustration ko chhota karna
            g2.scale(0.68, 0.68);

            g2.setColor(navy);

            // Head
            g2.fillOval(85, 10, 80, 100);

            // Body
            g2.fillRoundRect(
                    55, 125, 140, 190,
                    35, 35
            );

            // Arms
            g2.setStroke(new BasicStroke(
                    28,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            // Left arm
            g2.drawLine(65, 150, 25, 260);
            g2.drawLine(25, 260, 65, 315);

            // Right arm
            g2.drawLine(185, 150, 225, 260);
            g2.drawLine(225, 260, 185, 315);

            // Legs
            g2.fillRoundRect(
                    65, 300, 50, 125,
                    20, 20
            );

            g2.fillRoundRect(
                    135, 300, 50, 125,
                    20, 20
            );

            g2.dispose();
        }
    }
}
