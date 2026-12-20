package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.ItemService;

public class LostFoundGUI extends JFrame {
    private final ItemService service = new ItemService();

    private JTextField txtId, txtName, txtCategory, txtLocation, txtDate, txtSearch;
    private JComboBox<String> cmbType, cmbStatus;
    private JTable table;
    private DefaultTableModel tableModel;

    public LostFoundGUI() {
        setTitle("Campus Lost & Found");
        setSize(1000, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color navy = new Color(24, 37, 62);
        Color blue = new Color(47, 110, 166);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        root.setBackground(new Color(245, 247, 251));

        JLabel heading = new JLabel("CAMPUS LOST & FOUND", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(navy);
        root.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(7, 2, 9, 9));
        form.setBorder(BorderFactory.createTitledBorder("Item Information"));
        form.setBackground(Color.WHITE);

        txtId = new JTextField();
        txtName = new JTextField();
        txtCategory = new JTextField();
        txtLocation = new JTextField();
        txtDate = new JTextField();

        cmbType = new JComboBox<>(new String[]{"Lost", "Found"});
        cmbStatus = new JComboBox<>(new String[]{"Lost", "Found", "Returned"});

        addField(form, "Item ID:", txtId);
        addField(form, "Item Name:", txtName);
        addField(form, "Category:", txtCategory);
        addField(form, "Location:", txtLocation);
        addField(form, "Date (DD-MM-YYYY):", txtDate);
        addField(form, "Record Type:", cmbType);
        addField(form, "Status:", cmbStatus);

        String[] columns = {"Item ID", "Item Name", "Category", "Location", "Date", "Type", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Item Records"));

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(form, BorderLayout.WEST);
        center.add(scroll, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.setOpaque(false);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        actions.setOpaque(false);
        JButton add = button("Add Item", blue);
        JButton update = button("Update", navy);
        JButton delete = button("Delete", new Color(170, 55, 55));
        JButton search = button("Search", navy);
        JButton clear = button("Clear", new Color(100, 110, 125));
        for (JButton b : new JButton[]{add, update, delete, search, clear}) actions.add(b);

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchBar.setOpaque(false);
        txtSearch = new JTextField(16);
        searchBar.add(new JLabel("Search by Item ID:"));
        searchBar.add(txtSearch);

        bottom.add(searchBar, BorderLayout.NORTH);
        bottom.add(actions, BorderLayout.SOUTH);
        root.add(bottom, BorderLayout.SOUTH);

        add(root);

        add.addActionListener(e -> addItem());
        update.addActionListener(e -> updateItem());
        delete.addActionListener(e -> deleteItem());
        search.addActionListener(e -> searchItem());
        clear.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                loadSelectedItem();
            }
        });

        setVisible(true);
    }

    private void addField(JPanel panel, String label, JComponent component) {
        panel.add(new JLabel(label));
        panel.add(component);
    }

    private JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        return b;
    }

    private void addItem() {
        if (!validateFields()) return;

        Item item;
        if (cmbType.getSelectedItem().equals("Lost")) {
            item = new LostItem(txtId.getText().trim(), txtName.getText().trim(),
                    txtCategory.getText().trim(), txtLocation.getText().trim(),
                    txtDate.getText().trim(), cmbStatus.getSelectedItem().toString());
        } else {
            item = new FoundItem(txtId.getText().trim(), txtName.getText().trim(),
                    txtCategory.getText().trim(), txtLocation.getText().trim(),
                    txtDate.getText().trim(), cmbStatus.getSelectedItem().toString());
        }

        if (service.addItem(item)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item added successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "This Item ID already exists.");
        }
    }

    private void searchItem() {
        String id = txtSearch.getText().trim();
        if (id.isEmpty()) id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter an Item ID to search.");
            return;
        }

        Item item = service.searchItem(id);
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Item not found.");
            return;
        }

        txtId.setText(item.getItemId());
        txtName.setText(item.getItemName());
        txtCategory.setText(item.getCategory());
        txtLocation.setText(item.getLocation());
        txtDate.setText(item.getDate());
        cmbType.setSelectedItem(item.getType());
        cmbStatus.setSelectedItem(item.getStatus());

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 0).toString().equalsIgnoreCase(id)) {
                table.setRowSelectionInterval(i, i);
                break;
            }
        }
    }

    private void updateItem() {
        if (!validateFields()) return;

        boolean updated = service.updateItem(txtId.getText().trim(),
                txtName.getText().trim(), txtCategory.getText().trim(),
                txtLocation.getText().trim(), txtDate.getText().trim(),
                cmbStatus.getSelectedItem().toString());

        if (updated) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Item not found. Search or select an existing item first.");
        }
    }

    private void deleteItem() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter or select an Item ID.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this item?",
                "Delete Confirmation", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            if (service.deleteItem(id)) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "Item deleted successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Item not found.");
            }
        }
    }

    private boolean validateFields() {
        if (txtId.getText().trim().isEmpty()
                || txtName.getText().trim().isEmpty()
                || txtCategory.getText().trim().isEmpty()
                || txtLocation.getText().trim().isEmpty()
                || txtDate.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }
        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Item item : service.getAllItems()) {
            tableModel.addRow(new Object[]{
                    item.getItemId(), item.getItemName(), item.getCategory(),
                    item.getLocation(), item.getDate(), item.getType(), item.getStatus()
            });
        }
    }

    private void loadSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        txtId.setText(tableModel.getValueAt(row, 0).toString());
        txtName.setText(tableModel.getValueAt(row, 1).toString());
        txtCategory.setText(tableModel.getValueAt(row, 2).toString());
        txtLocation.setText(tableModel.getValueAt(row, 3).toString());
        txtDate.setText(tableModel.getValueAt(row, 4).toString());
        cmbType.setSelectedItem(tableModel.getValueAt(row, 5).toString());
        cmbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCategory.setText("");
        txtLocation.setText("");
        txtDate.setText("");
        txtSearch.setText("");
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
    }
}
