package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Flower;
import model.Plant;
import model.Tree;
import service.PlantService;

public class PlantGUI extends JFrame {

    private static final Color BLACK = Color.BLACK;
    private static final Color WHITE = Color.WHITE;
    private static final Color SOFT = new Color(245, 245, 245);
    private static final Color ZEBRA = new Color(242, 242, 242);
    private static final Color LINE = new Color(200, 200, 200);

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtLocation;
    private JTextField txtWater;
    private JTextField txtExtra;
    private JRadioButton rdoFlower;
    private JRadioButton rdoTree;
    private JLabel lblExtra;
    private JLabel lblStatus;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnSort;
    private JButton btnClear;

    private JTable plantTable;
    private DefaultTableModel tableModel;
    private PlantService plantService;

    public PlantGUI() {
        plantService = new PlantService();

        setTitle("Plant Care Manager");
        setSize(1250, 760);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(WHITE);
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildBody(), BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);
        add(root);

        attachEvents();
        refreshTable();
        setVisible(true);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("PLANT CARE MANAGER");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel("Keep every plant watered on time");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(190, 190, 190));

        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);
        return header;
    }

    private JPanel buildBody() {
        JPanel body = new JPanel(new BorderLayout(20, 0));
        body.setBackground(WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        body.add(buildFormCard(), BorderLayout.WEST);
        body.add(buildTableCard(), BorderLayout.CENTER);
        return body;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 10));
        footer.setBackground(SOFT);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, LINE));

        lblStatus = new JLabel("Total plants: 0");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 13));
        lblStatus.setForeground(BLACK);
        footer.add(lblStatus);
        return footer;
    }

    private JPanel buildFormCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(SOFT);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        card.setPreferredSize(new Dimension(360, 0));

        JLabel head = new JLabel("Plant Details");
        head.setFont(new Font("Arial", Font.BOLD, 18));
        head.setForeground(BLACK);
        head.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(head);
        card.add(Box.createVerticalStrut(12));

        txtId = createField();
        card.add(createFieldLabel("Plant ID"));
        card.add(txtId);
        card.add(Box.createVerticalStrut(10));

        txtName = createField();
        card.add(createFieldLabel("Plant Name"));
        card.add(txtName);
        card.add(Box.createVerticalStrut(10));

        txtLocation = createField();
        card.add(createFieldLabel("Location"));
        card.add(txtLocation);
        card.add(Box.createVerticalStrut(10));

        txtWater = createField();
        card.add(createFieldLabel("Water Every (days)"));
        card.add(txtWater);
        card.add(Box.createVerticalStrut(10));

        card.add(createFieldLabel("Plant Type"));
        card.add(buildTypeRow());
        card.add(Box.createVerticalStrut(10));

        lblExtra = createFieldLabel("Flower Color");
        txtExtra = createField();
        card.add(lblExtra);
        card.add(txtExtra);
        card.add(Box.createVerticalStrut(18));

        card.add(buildButtonPanel());
        card.add(Box.createVerticalGlue());
        return card;
    }

    private JPanel buildTypeRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setBackground(SOFT);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        rdoFlower = createRadio("Flower");
        rdoTree = createRadio("Tree");
        rdoFlower.setSelected(true);

        ButtonGroup group = new ButtonGroup();
        group.add(rdoFlower);
        group.add(rdoTree);

        row.add(rdoFlower);
        row.add(Box.createHorizontalStrut(20));
        row.add(rdoTree);
        return row;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 10, 10));
        panel.setBackground(SOFT);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setPreferredSize(new Dimension(300, 82));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 82));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnSort = new JButton("Sort");
        btnClear = new JButton("Clear");

        btnSort.setToolTipText("Sort by watering days");

        styleButton(btnAdd, true);
        styleButton(btnUpdate, false);
        styleButton(btnDelete, false);
        styleButton(btnSearch, false);
        styleButton(btnSort, false);
        styleButton(btnClear, false);

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnSearch);
        panel.add(btnSort);
        panel.add(btnClear);
        return panel;
    }

    private JPanel buildTableCard() {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(WHITE);

        JLabel head = new JLabel("Plant Records");
        head.setFont(new Font("Arial", Font.BOLD, 18));
        head.setForeground(BLACK);
        card.add(head, BorderLayout.NORTH);

        String[] columns = {"ID", "Type", "Name", "Location", "Water (days)", "Special Info"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        plantTable = new JTable(tableModel);
        plantTable.setFont(new Font("Arial", Font.PLAIN, 14));
        plantTable.setRowHeight(32);
        plantTable.setShowVerticalLines(false);
        plantTable.setGridColor(LINE);
        plantTable.setIntercellSpacing(new Dimension(0, 1));
        plantTable.setFillsViewportHeight(true);
        plantTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(
                        table, value, false, false, row, column);
                setBackground(BLACK);
                setForeground(WHITE);
                setFont(new Font("Arial", Font.BOLD, 14));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        };
        plantTable.getTableHeader().setDefaultRenderer(headerRenderer);
        plantTable.getTableHeader().setPreferredSize(new Dimension(0, 36));
        plantTable.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer rowRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, false, row, column);
                if (isSelected) {
                    c.setBackground(BLACK);
                    c.setForeground(WHITE);
                } else {
                    c.setBackground(row % 2 == 0 ? WHITE : ZEBRA);
                    c.setForeground(BLACK);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        };
        plantTable.setDefaultRenderer(Object.class, rowRenderer);

        JScrollPane scrollPane = new JScrollPane(plantTable);
        scrollPane.getViewport().setBackground(WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(LINE));
        card.add(scrollPane, BorderLayout.CENTER);
        return card;
    }

    private void attachEvents() {
        btnAdd.addActionListener(e -> addPlant());
        btnUpdate.addActionListener(e -> updatePlant());
        btnDelete.addActionListener(e -> deletePlant());
        btnSearch.addActionListener(e -> searchPlant());
        btnSort.addActionListener(e -> sortPlants());
        btnClear.addActionListener(e -> clearFields());

        rdoFlower.addActionListener(e -> updateExtraLabel());
        rdoTree.addActionListener(e -> updateExtraLabel());

        plantTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedPlant();
            }
        });
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(BLACK);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setBackground(WHITE);
        field.setForeground(BLACK);
        field.setCaretColor(BLACK);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLACK),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setPreferredSize(new Dimension(300, 34));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        return field;
    }

    private JRadioButton createRadio(String text) {
        JRadioButton radio = new JRadioButton(text);
        radio.setBackground(SOFT);
        radio.setForeground(BLACK);
        radio.setFont(new Font("Arial", Font.BOLD, 14));
        radio.setFocusPainted(false);
        return radio;
    }

    private void styleButton(JButton button, boolean primary) {
        button.setBackground(primary ? BLACK : WHITE);
        button.setForeground(primary ? WHITE : BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBorder(BorderFactory.createLineBorder(BLACK, 1));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private String getSelectedType() {
        return rdoFlower.isSelected() ? "Flower" : "Tree";
    }

    private void setSelectedType(String type) {
        if ("Flower".equals(type)) {
            rdoFlower.setSelected(true);
        } else {
            rdoTree.setSelected(true);
        }
        updateExtraLabel();
    }

    private void updateExtraLabel() {
        if ("Flower".equals(getSelectedType())) {
            lblExtra.setText("Flower Color");
        } else {
            lblExtra.setText("Height (feet)");
        }
    }

    private void addPlant() {
        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String location = txtLocation.getText().trim();
        int water = Integer.parseInt(txtWater.getText().trim());
        String extra = txtExtra.getText().trim();

        Plant plant;
        if ("Flower".equals(getSelectedType())) {
            plant = new Flower(id, name, location, water, extra);
        } else {
            plant = new Tree(id, name, location, water, Double.parseDouble(extra));
        }

        boolean added = plantService.addPlant(plant);

        if (added) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Plant added successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Plant ID already exists!");
        }
    }

    private void searchPlant() {
        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Plant ID.");
            return;
        }

        Plant plant = plantService.searchPlant(id);

        if (plant != null) {
            setSelectedType(plant.getType());
            txtName.setText(plant.getName());
            txtLocation.setText(plant.getLocation());
            txtWater.setText(String.valueOf(plant.getWaterEveryDays()));
            txtExtra.setText(extractExtraValue(plant));
            JOptionPane.showMessageDialog(this, "Plant found successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Plant not found!");
        }
    }

    private void updatePlant() {
        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        Plant existing = plantService.searchPlant(id);

        if (existing == null) {
            JOptionPane.showMessageDialog(this, "Plant not found!");
            return;
        }

        if (!existing.getType().equals(getSelectedType())) {
            JOptionPane.showMessageDialog(this,
                    "Plant type cannot be changed. This ID belongs to a "
                            + existing.getType() + ".");
            return;
        }

        String name = txtName.getText().trim();
        String location = txtLocation.getText().trim();
        int water = Integer.parseInt(txtWater.getText().trim());
        String extra = txtExtra.getText().trim();

        plantService.updatePlant(id, name, location, water, extra);
        refreshTable();
        JOptionPane.showMessageDialog(this, "Plant updated successfully!");
        clearFields();
    }

    private void deletePlant() {
        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Plant ID.");
            return;
        }

        Plant plant = plantService.searchPlant(id);

        if (plant == null) {
            JOptionPane.showMessageDialog(this, "Plant not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this plant?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            plantService.deletePlant(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Plant deleted successfully!");
            clearFields();
        }
    }

    private void sortPlants() {
        plantService.sortByWatering();
        refreshTable();
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtLocation.setText("");
        txtWater.setText("");
        txtExtra.setText("");
        setSelectedType("Flower");
        plantTable.clearSelection();
    }

    private String extractExtraValue(Plant plant) {
        if (plant instanceof Flower) {
            return ((Flower) plant).getColor();
        } else if (plant instanceof Tree) {
            return String.valueOf(((Tree) plant).getHeightFeet());
        }
        return "";
    }

    private boolean validateFields() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String location = txtLocation.getText().trim();
        String waterText = txtWater.getText().trim();
        String extra = txtExtra.getText().trim();

        if (id.isEmpty() || name.isEmpty() || location.isEmpty()
                || waterText.isEmpty() || extra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }

        try {
            int water = Integer.parseInt(waterText);
            if (water < 1 || water > 365) {
                JOptionPane.showMessageDialog(this,
                        "Watering days must be between 1 and 365.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Watering days must be a whole number.");
            return false;
        }

        if ("Tree".equals(getSelectedType())) {
            try {
                double height = Double.parseDouble(extra);
                if (height <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Height must be greater than 0.");
                    return false;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid height.");
                return false;
            }
        }

        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        int flowers = 0;
        int trees = 0;

        for (Plant p : plantService.getAllPlants()) {
            Object[] row = {
                    p.getPlantId(),
                    p.getType(),
                    p.getName(),
                    p.getLocation(),
                    p.getWaterEveryDays(),
                    p.getSpecialInfo()
            };
            tableModel.addRow(row);

            if (p instanceof Flower) {
                flowers++;
            } else if (p instanceof Tree) {
                trees++;
            }
        }

        lblStatus.setText("Total plants: " + (flowers + trees)
                + "        Flowers: " + flowers
                + "        Trees: " + trees);
    }

    private void loadSelectedPlant() {
        int selectedRow = plantTable.getSelectedRow();

        if (selectedRow >= 0) {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            setSelectedType(tableModel.getValueAt(selectedRow, 1).toString());
            txtName.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtLocation.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtWater.setText(tableModel.getValueAt(selectedRow, 4).toString());

            Plant plant = plantService.searchPlant(
                    tableModel.getValueAt(selectedRow, 0).toString());
            if (plant != null) {
                txtExtra.setText(extractExtraValue(plant));
            }
        }
    }
}