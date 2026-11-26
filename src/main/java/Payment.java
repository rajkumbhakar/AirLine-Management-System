
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Payment extends JFrame implements ActionListener {

    JButton payButton, cancelButton;
    JLabel amountLabel;

    JTextField nameField, cardNumberField, expiryField;
    JPasswordField cvvField;

    Runnable onSuccess;

    Color navy = new Color(15, 45, 85);
    Color blue = new Color(30, 110, 210);
    Color lightBlue = new Color(235, 245, 255);

    public Payment(String amount, Runnable onSuccess) {

        this.onSuccess = onSuccess;

        setTitle("Airline Reservation System - Payment");
        setSize(520, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Gradient Background
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(20, 75, 145),
                        getWidth(), getHeight(),
                        new Color(100, 180, 245)
                ));

                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(null);
        setContentPane(background);

        // Main Payment Card
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(35, 25, 435, 510);

        card.setBorder(new LineBorder(
                new Color(220, 230, 240), 1, true
        ));

        background.add(card);

        // Heading
        JLabel heading = new JLabel("SECURE PAYMENT");
        heading.setBounds(30, 20, 375, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 25));
        heading.setForeground(navy);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(heading);

        JLabel subtitle = new JLabel("Complete your flight booking");
        subtitle.setBounds(30, 58, 375, 25);
        subtitle.setFont(new Font("Tahoma", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(subtitle);

        // Amount Panel
        JPanel amountPanel = new JPanel(null);
        amountPanel.setBounds(25, 100, 385, 65);
        amountPanel.setBackground(lightBlue);
        amountPanel.setBorder(new LineBorder(
                new Color(210, 225, 245), 1, true
        ));
        card.add(amountPanel);

        JLabel lblAmount = new JLabel("TOTAL AMOUNT");
        lblAmount.setBounds(15, 10, 150, 20);
        lblAmount.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblAmount.setForeground(navy);
        amountPanel.add(lblAmount);

        amountLabel = new JLabel("₹ " + amount);
        amountLabel.setBounds(15, 30, 350, 28);
        amountLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
        amountLabel.setForeground(blue);
        amountPanel.add(amountLabel);

        // Card Holder Name
        addLabel(card, "Card Holder Name", 25, 185);

        nameField = addTextField(card, 25, 210, 385, 35);

        // Card Number
        addLabel(card, "Card Number", 25, 260);

        cardNumberField = addTextField(
                card, 25, 285, 385, 35
        );
        cardNumberField.setToolTipText("Enter 12 to 19 digit card number");

        // Expiry Date
        addLabel(card, "Expiry Date (MM/YY)", 25, 335);

        expiryField = addTextField(card, 25, 360, 180, 35);
        expiryField.setToolTipText("Example: 08/28");

        // CVV
        addLabel(card, "CVV", 230, 335);

        cvvField = new JPasswordField();
        cvvField.setBounds(230, 360, 180, 35);
        styleField(cvvField);
        card.add(cvvField);

        // Pay Button
        payButton = new JButton("PAY NOW");
        payButton.setBounds(25, 425, 185, 45);
        styleButton(payButton, blue);
        payButton.addActionListener(this);
        card.add(payButton);

        // Cancel Button
        cancelButton = new JButton("CANCEL");
        cancelButton.setBounds(225, 425, 185, 45);
        styleButton(cancelButton, navy);
        cancelButton.addActionListener(this);
        card.add(cancelButton);

        JLabel secureLabel = new JLabel(
                "Demo payment screen - no real payment processed"
        );
        secureLabel.setBounds(15, 475, 405, 20);
        secureLabel.setFont(new Font("Tahoma", Font.PLAIN, 11));
        secureLabel.setForeground(Color.GRAY);
        secureLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(secureLabel);

        setVisible(true);
    }

    private void addLabel(JPanel panel, String text,
                          int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 300, 22);
        label.setFont(new Font("Tahoma", Font.BOLD, 13));
        label.setForeground(navy);
        panel.add(label);
    }

    private JTextField addTextField(JPanel panel,
                                    int x, int y,
                                    int width, int height) {

        JTextField field = new JTextField();
        field.setBounds(x, y, width, height);
        styleField(field);
        panel.add(field);

        return field;
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Tahoma", Font.PLAIN, 15));
        field.setBackground(new Color(250, 252, 255));
        field.setForeground(navy);
        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(190, 210, 235), 1),
                new EmptyBorder(5, 10, 5, 10)
        ));
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Tahoma", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == payButton) {

            String name = nameField.getText().trim();
            String card = cardNumberField.getText().replaceAll("\\s", "");
            String expiry = expiryField.getText().trim();
            String cvv = new String(cvvField.getPassword());

            if (name.isEmpty() || card.isEmpty()
                    || expiry.isEmpty() || cvv.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Please fill all payment details"
                );
                return;
            }

            if (!card.matches("\\d{12,19}")) {

                JOptionPane.showMessageDialog(
                        this, "Enter a valid card number"
                );
                return;
            }

            if (!expiry.matches("(0[1-9]|1[0-2])/\\d{2}")) {

                JOptionPane.showMessageDialog(
                        this, "Expiry format should be MM/YY"
                );
                return;
            }

            if (!cvv.matches("\\d{3,4}")) {

                JOptionPane.showMessageDialog(
                        this, "Enter valid CVV"
                );
                return;
            }

            // Demo only - no real bank payment
            JOptionPane.showMessageDialog(
                    this,
                    "Demo Payment Successful!\nYour booking will continue."
            );

            dispose();

            if (onSuccess != null) {
                onSuccess.run();
            }

        } else if (ae.getSource() == cancelButton) {

            dispose();
        }
    }
}
