
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class FlightInfo extends JFrame {

    private JTable table;
    private JTextField searchField;
    private JLabel totalFlights;

    private final Color navy = new Color(8, 43, 88);
    private final Color red = new Color(220, 30, 55);
    private final Color lightBg = new Color(240, 246, 253);

    public FlightInfo() {

        setTitle("Air India - Flight Information");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Main background
        getContentPane().setBackground(lightBg);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setPreferredSize(new Dimension(1000, 105));
        header.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(navy);

        JLabel title = new JLabel("FLIGHT INFORMATION");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("AIR INDIA  |  AVAILABLE FLIGHTS");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(210, 225, 245));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel brand = new JLabel("AIR INDIA");
        brand.setFont(new Font("Arial", Font.BOLD, 24));
        brand.setForeground(new Color(255, 90, 60));
        header.add(brand, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= SEARCH PANEL =================

        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel searchLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
        searchLeft.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search Flight");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 16));
        searchLabel.setForeground(navy);

        searchField = new JTextField(25);
        searchField.setFont(new Font("Arial", Font.PLAIN, 15));
        searchField.setPreferredSize(new Dimension(300, 35));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 205, 220)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton);

        searchLeft.add(searchLabel);
        searchLeft.add(searchField);
        searchLeft.add(refreshButton);

        totalFlights = new JLabel("Flights: 0");
        totalFlights.setFont(new Font("Arial", Font.BOLD, 15));
        totalFlights.setForeground(navy);

        searchPanel.add(searchLeft, BorderLayout.WEST);
        searchPanel.add(totalFlights, BorderLayout.EAST);

        // ================= TABLE =================

        table = new JTable();
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setRowHeight(35);
        table.setForeground(new Color(35, 50, 70));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(210, 230, 250));
        table.setSelectionForeground(navy);
        table.setGridColor(new Color(220, 230, 240));
        table.setShowVerticalLines(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 15));
        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 45));
        tableHeader.setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(lightBg);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ================= FOOTER =================

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(navy);
        footer.setPreferredSize(new Dimension(1000, 45));
        footer.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JLabel footerText = new JLabel(
                "Air India Airline Reservation System"
        );
        footerText.setFont(new Font("Arial", Font.PLAIN, 13));
        footerText.setForeground(Color.WHITE);

        JLabel footerRight = new JLabel("Safe Journey!");
        footerRight.setFont(new Font("Arial", Font.BOLD, 13));
        footerRight.setForeground(Color.WHITE);

        footer.add(footerText, BorderLayout.WEST);
        footer.add(footerRight, BorderLayout.EAST);

        add(footer, BorderLayout.SOUTH);

        // ================= EVENTS =================

        refreshButton.addActionListener(e -> loadFlights());

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    public void insertUpdate(DocumentEvent e) {
                        searchFlights();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        searchFlights();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        searchFlights();
                    }
                }
        );

        loadFlights();

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(red);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(110, 35));
    }

    // Load flight information from database
    private void loadFlights() {

        try {
            conn c = new conn();

            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM flight"
            );

            table.setModel(DbUtils.resultSetToTableModel(rs));

            totalFlights.setText(
                    "Flights: " + table.getRowCount()
            );

            // Apply styling again after model is loaded
            table.setRowHeight(35);
            table.setFont(new Font("Arial", Font.PLAIN, 15));

            table.getTableHeader().setFont(
                    new Font("Arial", Font.BOLD, 15)
            );

            table.getTableHeader().setBackground(navy);
            table.getTableHeader().setForeground(Color.WHITE);

        } catch (Exception e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load flight information.\n"
                            + "Please check your database connection.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Search in all table columns
    private void searchFlights() {

        if (!(table.getModel() instanceof TableModel)) {
            return;
        }

        TableRowSorter<TableModel> sorter =
                new TableRowSorter<>(table.getModel());

        table.setRowSorter(sorter);

        String text = searchField.getText().trim();

        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter("(?i)" +
                            java.util.regex.Pattern.quote(text))
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new FlightInfo());
    }
}
