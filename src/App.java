import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class App extends JFrame {

    private final String URL =
            "jdbc:sqlserver://localhost;"
            + "instanceName=SQLEXPRESS;"
            + "databaseName=CarManagementDB;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private final Color BACKGROUND = new Color(15, 23, 42);
    private final Color PANEL = new Color(30, 41, 59);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color WHITE = new Color(241, 245, 249);
    private final Color MUTED = new Color(148, 163, 184);

    private JTextField brandField, modelField, yearField;
    private JTextField engineField, priceField, searchField;

    private JTable carTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    private JLabel totalLabel;
    private JLabel averageLabel;

    public App() {
        setTitle("Car Management System | Tolga Izet | FN: 24180265");
        setSize(1150, 750);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        UIManager.put("OptionPane.background", PANEL);
        UIManager.put("Panel.background", PANEL);
        UIManager.put("OptionPane.messageForeground", WHITE);

        createMenu();
        createHeader();
        createMainContent();
        createFooter();

        loadCars();
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(PANEL);
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JMenu fileMenu = new JMenu("File");
        JMenu carsMenu = new JMenu("Cars");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem refreshItem = new JMenuItem("Refresh");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem addItem = new JMenuItem("Add Car");
        JMenuItem clearItem = new JMenuItem("Clear Fields");
        JMenuItem aboutItem = new JMenuItem("About");

        refreshItem.addActionListener(e -> loadCars());
        exitItem.addActionListener(e -> dispose());
        addItem.addActionListener(e -> addCar());
        clearItem.addActionListener(e -> clearFields());

        aboutItem.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Car Management System\nJava Swing + SQL Server\n\nName: Толга Изет\nFaculty Number: 24180265\nGroup: 199\nUniversity: UNWE\nEmail: tizet_24180265@unwe.bg",
                        "About",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        carsMenu.add(addItem);
        carsMenu.add(clearItem);

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(carsMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setBackground(BACKGROUND);

        JLabel title = new JLabel("CAR MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel("Vehicle inventory and database management");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        titles.add(title);
        titles.add(Box.createVerticalStrut(7));
        titles.add(subtitle);

        JLabel status = new JLabel("  ●  DATABASE CONNECTED  ");
        status.setFont(new Font("Arial", Font.BOLD, 11));
        status.setForeground(new Color(74, 222, 128));

        header.add(titles, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(BACKGROUND);
        main.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));

        JPanel stats = new JPanel(new GridLayout(1, 2, 15, 0));
        stats.setBackground(BACKGROUND);

        totalLabel = new JLabel("0");
        averageLabel = new JLabel("0.00");

        stats.add(createStatCard("TOTAL VEHICLES", totalLabel));
        stats.add(createStatCard("AVERAGE PRICE", averageLabel));

        JPanel upper = new JPanel(new BorderLayout(0, 15));
        upper.setBackground(BACKGROUND);
        upper.add(stats, BorderLayout.NORTH);
        upper.add(createForm(), BorderLayout.CENTER);

        main.add(upper, BorderLayout.NORTH);
        main.add(createTablePanel(), BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String heading, JLabel value) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBackground(PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel label = new JLabel(heading);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.BOLD, 12));

        value.setForeground(WHITE);
        value.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    private JPanel createForm() {
        JPanel form = new JPanel(new GridLayout(2, 5, 12, 8));
        form.setBackground(PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(51, 65, 85)),
                        "CAR INFORMATION",
                        0, 0,
                        new Font("Arial", Font.BOLD, 12),
                        WHITE
                ),
                BorderFactory.createEmptyBorder(10, 12, 12, 12)
        ));

        brandField = createTextField();
        modelField = createTextField();
        yearField = createTextField();
        engineField = createTextField();
        priceField = createTextField();

        addFormField(form, "BRAND", brandField);
        addFormField(form, "MODEL", modelField);
        addFormField(form, "YEAR", yearField);
        addFormField(form, "ENGINE", engineField);
        addFormField(form, "PRICE", priceField);

        return form;
    }

    private void addFormField(JPanel panel, String name, JTextField field) {
        JPanel item = new JPanel(new BorderLayout(0, 5));
        item.setBackground(PANEL);

        JLabel label = new JLabel(name);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.BOLD, 11));

        item.add(label, BorderLayout.NORTH);
        item.add(field, BorderLayout.CENTER);

        panel.add(item);
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(15, 23, 42));
        field.setForeground(WHITE);
        field.setCaretColor(WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)
        ));
        return field;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(BACKGROUND);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BACKGROUND);

        JLabel heading = new JLabel("VEHICLE INVENTORY");
        heading.setForeground(WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 15));

        searchField = createTextField();
        searchField.setPreferredSize(new Dimension(250, 34));
        searchField.setToolTipText("Search by brand or model");

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {
                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        filterTable();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        filterTable();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        filterTable();
                    }
                }
        );

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setBackground(BACKGROUND);

        JLabel searchLabel = new JLabel("SEARCH");
        searchLabel.setForeground(MUTED);
        searchLabel.setFont(new Font("Arial", Font.BOLD, 11));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);

        top.add(heading, BorderLayout.WEST);
        top.add(searchPanel, BorderLayout.EAST);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "BRAND", "MODEL", "YEAR", "ENGINE", "PRICE"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carTable = new JTable(tableModel);
        carTable.setRowHeight(32);
        carTable.setFont(new Font("Arial", Font.PLAIN, 13));
        carTable.setBackground(PANEL);
        carTable.setForeground(WHITE);
        carTable.setSelectionBackground(BLUE);
        carTable.setSelectionForeground(Color.WHITE);
        carTable.setGridColor(new Color(51, 65, 85));
        carTable.setShowVerticalLines(false);
        carTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        carTable.setFillsViewportHeight(true);

        carTable.getTableHeader().setBackground(new Color(30, 58, 95));
        carTable.getTableHeader().setForeground(WHITE);
        carTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        carTable.getTableHeader().setPreferredSize(new Dimension(0, 38));
        carTable.getTableHeader().setReorderingAllowed(false);

        sorter = new TableRowSorter<>(tableModel);
        carTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(carTable);
        scroll.getViewport().setBackground(PANEL);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));

        carTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedCar();
            }
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actions.setBackground(BACKGROUND);

        JButton addButton = createButton("ADD CAR", BLUE);
        JButton updateButton = createButton("UPDATE", new Color(8, 145, 178));
        JButton deleteButton = createButton("DELETE", new Color(185, 28, 28));
        JButton clearButton = createButton("CLEAR", new Color(71, 85, 105));
        JButton refreshButton = createButton("REFRESH", new Color(22, 101, 52));

        addButton.addActionListener(e -> addCar());
        updateButton.addActionListener(e -> updateCar());
        deleteButton.addActionListener(e -> deleteCar());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadCars());

        actions.add(addButton);
        actions.add(updateButton);
        actions.add(deleteButton);
        actions.add(clearButton);
        actions.add(refreshButton);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(actions, BorderLayout.SOUTH);

        return panel;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(11, 17, 11, 17));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void createFooter() {
        JLabel footer = new JLabel(
                "  CAR MANAGEMENT SYSTEM  |  JAVA SWING  |  SQL SERVER  "
        );
        footer.setForeground(MUTED);
        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        footer.setBackground(PANEL);
        footer.setOpaque(true);

        add(footer, BorderLayout.SOUTH);
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private void loadCars() {
        tableModel.setRowCount(0);

        String sql = "SELECT * FROM Cars";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("Id"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("Year"),
                        rs.getString("Engine"),
                        rs.getBigDecimal("Price")
                });
            }

            updateStatistics();

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void updateStatistics() {
        int count = tableModel.getRowCount();
        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < count; i++) {
            Object value = tableModel.getValueAt(i, 5);
            if (value != null) {
                total = total.add(new BigDecimal(value.toString()));
            }
        }

        BigDecimal average = count == 0
                ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(count), 2,
                        java.math.RoundingMode.HALF_UP);

        totalLabel.setText(String.valueOf(count));
        averageLabel.setText(average.toPlainString());
    }

    private void filterTable() {
        String text = searchField.getText().trim();

        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text), 1, 2)
            );
        }
    }

    private boolean validateFields() {
        if (brandField.getText().trim().isEmpty()
                || modelField.getText().trim().isEmpty()
                || yearField.getText().trim().isEmpty()
                || engineField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill in all fields.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        try {
            int year = Integer.parseInt(yearField.getText().trim());
            BigDecimal price = new BigDecimal(priceField.getText().trim());

            if (year < 1886 || year > 2100 || price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Enter a valid year and a positive price.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        return true;
    }

    private void addCar() {
        if (!validateFields()) return;

        String sql = "INSERT INTO Cars (Brand, Model, Year, Engine, Price) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            fillStatement(ps);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Car added successfully!");
            loadCars();
            clearFields();

        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void updateCar() {
        int row = carTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car first.");
            return;
        }

        if (!validateFields()) return;

        int modelRow = carTable.convertRowIndexToModel(row);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        String sql = "UPDATE Cars SET Brand=?, Model=?, Year=?, "
                   + "Engine=?, Price=? WHERE Id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            fillStatement(ps);
            ps.setInt(6, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Car updated successfully!");
            loadCars();
            clearFields();

        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void deleteCar() {
        int row = carTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car first.");
            return;
        }

        int modelRow = carTable.convertRowIndexToModel(row);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this car?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (answer != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM Cars WHERE Id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Car deleted successfully!");
            loadCars();
            clearFields();

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void fillStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, brandField.getText().trim());
        ps.setString(2, modelField.getText().trim());
        ps.setInt(3, Integer.parseInt(yearField.getText().trim()));
        ps.setString(4, engineField.getText().trim());
        ps.setBigDecimal(5,
                new BigDecimal(priceField.getText().trim()));
    }

    private void showSelectedCar() {
        int row = carTable.getSelectedRow();
        if (row == -1) return;

        int modelRow = carTable.convertRowIndexToModel(row);

        brandField.setText(String.valueOf(tableModel.getValueAt(modelRow, 1)));
        modelField.setText(String.valueOf(tableModel.getValueAt(modelRow, 2)));
        yearField.setText(String.valueOf(tableModel.getValueAt(modelRow, 3)));
        engineField.setText(String.valueOf(tableModel.getValueAt(modelRow, 4)));
        priceField.setText(String.valueOf(tableModel.getValueAt(modelRow, 5)));
    }

    private void clearFields() {
        brandField.setText("");
        modelField.setText("");
        yearField.setText("");
        engineField.setText("");
        priceField.setText("");
        carTable.clearSelection();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
