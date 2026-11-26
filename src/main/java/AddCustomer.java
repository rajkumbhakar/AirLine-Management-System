
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class AddCustomer extends JFrame implements ActionListener {

    JTextField tfname, tfphone, tfaddress, tfaadhar, tfnationality;
    JRadioButton rbmale, rbfemale;
    JButton save;

    public AddCustomer() {

        setTitle("Air India - Add Passenger");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);

        // Background
        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(null);
        setContentPane(background);

        // Header
        JLabel logo = new JLabel("AIR INDIA");
        logo.setBounds(70, 25, 250, 40);
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(new Color(190, 25, 55));
        background.add(logo);

        JLabel heading = new JLabel("ADD PASSENGER DETAILS");
        heading.setBounds(70, 75, 600, 45);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(8, 39, 83));
        background.add(heading);

        JLabel subtitle = new JLabel(
                "Enter passenger information to continue"
        );
        subtitle.setBounds(75, 120, 500, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(new Color(50, 65, 85));
        background.add(subtitle);

        // Form panel
        JPanel form = new JPanel();
        form.setLayout(null);
        form.setOpaque(false);
        form.setBounds(55, 165, 610, 455);
        background.add(form);

        // Name
        addLabel(form, "Full Name", 25, 25);
        tfname = addField(form, 220, 25);

        // Nationality
        addLabel(form, "Nationality", 25, 85);
        tfnationality = addField(form, 220, 85);

        // Aadhaar
        addLabel(form, "Aadhaar Number", 25, 145);
        tfaadhar = addField(form, 220, 145);

        // Address
        addLabel(form, "Address", 25, 205);
        tfaddress = addField(form, 220, 205);

        // Mobile
        addLabel(form, "Mobile Number", 25, 265);
        tfphone = addField(form, 220, 265);

        // Gender
        addLabel(form, "Gender", 25, 325);

        rbmale = new JRadioButton("Male");
        rbmale.setBounds(220, 325, 100, 35);
        styleRadio(rbmale);
        form.add(rbmale);

        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(330, 325, 120, 35);
        styleRadio(rbfemale);
        form.add(rbfemale);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbmale);
        genderGroup.add(rbfemale);

        // Save button
        save = new JButton("SAVE PASSENGER");
        save.setBounds(220, 390, 230, 45);
        save.setFont(new Font("Arial", Font.BOLD, 16));
        save.setBackground(new Color(8, 39, 83));
        save.setForeground(Color.WHITE);
        save.setFocusPainted(false);
        save.setBorderPainted(false);
        save.setCursor(new Cursor(Cursor.HAND_CURSOR));
        save.addActionListener(this);
        form.add(save);

        // Passenger illustration
        JLabel passengerImage = new JLabel();
        passengerImage.setBounds(720, 210, 300, 370);

        ImageIcon icon = loadImage(
                "src/main/java/icons/emp.png",
                "/icons/emp.png"
        );

        if (icon != null) {
            Image scaled = icon.getImage().getScaledInstance(
                    250, 350, Image.SCALE_SMOOTH
            );
            passengerImage.setIcon(new ImageIcon(scaled));
        }

        background.add(passengerImage);

        setVisible(true);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 180, 35);
        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(new Color(8, 39, 83));
        panel.add(label);
    }

    private JTextField addField(JPanel panel, int x, int y) {

        JTextField field = new JTextField();
        field.setBounds(x, y, 300, 38);
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setForeground(new Color(25, 40, 60));
        field.setBackground(Color.WHITE);
        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(160, 185, 215), 1
                        ),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        panel.add(field);
        return field;
    }

    private void styleRadio(JRadioButton radio) {

        radio.setFont(new Font("Arial", Font.BOLD, 15));
        radio.setForeground(new Color(8, 39, 83));
        radio.setOpaque(false);
        radio.setFocusPainted(false);
    }

    private ImageIcon loadImage(String filePath, String resourcePath) {

        File file = new File(filePath);

        if (file.exists()) {
            return new ImageIcon(file.getAbsolutePath());
        }

        java.net.URL url = getClass().getResource(resourcePath);

        if (url != null) {
            return new ImageIcon(url);
        }

        return null;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String name = tfname.getText().trim();
        String nationality = tfnationality.getText().trim();
        String phone = tfphone.getText().trim();
        String address = tfaddress.getText().trim();
        String aadhar = tfaadhar.getText().trim();

        String gender = "";

        if (rbmale.isSelected()) {
            gender = "Male";
        } else if (rbfemale.isSelected()) {
            gender = "Female";
        }

        // Validation
        if (name.isEmpty() || nationality.isEmpty()
                || phone.isEmpty() || address.isEmpty()
                || aadhar.isEmpty() || gender.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields and select gender."
            );
            return;
        }

        try {

            conn c = new conn();

            // Existing passenger table structure
            String query = "INSERT INTO passenger VALUES ('"
                    + name + "', '"
                    + nationality + "', '"
                    + phone + "', '"
                    + address + "', '"
                    + aadhar + "', '"
                    + gender + "')";

            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(
                    this,
                    "Passenger Details Added Successfully!"
            );

            dispose();

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save passenger details.\n"
                            + "Please check database connection."
            );
        }
    }

    // Air India matching background
    class BackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            // Sky blue gradient
            GradientPaint sky = new GradientPaint(
                    0, 0,
                    new Color(225, 239, 255),
                    0, getHeight(),
                    new Color(150, 195, 240)
            );

            g2.setPaint(sky);
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Bottom navy wave area
            g2.setColor(new Color(8, 39, 83));
            g2.fillRect(
                    0,
                    getHeight() - 18,
                    getWidth(),
                    18
            );

            // Orange-red accent line
            g2.setColor(new Color(235, 90, 35));
            g2.fillRect(
                    0,
                    getHeight() - 23,
                    getWidth(),
                    5
            );

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new AddCustomer());
    }
}
