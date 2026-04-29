import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ProductForm extends JFrame {
    private JPanel mainPanel;
    private JTable tableProducts;
    private JTextField txtName;
    private JTextField txtQuantity;
    private JTextField txtPrice;
    private JButton btnAdd;
    private JLabel lblTotalValue;

    private ProductDAO dao = new ProductDAO();

    public ProductForm() {
        setContentPane(mainPanel);
        setTitle("System Zarządzania Magazynem");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);

        String[] columns = {"ID", "Nazwa", "Ilość", "Cena"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        tableProducts.setModel(model);

        btnAdd.addActionListener(e -> {
            String name = txtName.getText();
            int qty = Integer.parseInt(txtQuantity.getText());
            double price = Double.parseDouble(txtPrice.getText());
            Product p = new Product(name, qty, price);

            dao.addProduct(p);
            refreshUI();
            clearFields();
        });
        pack();
    }

    private void refreshUI() {
        DefaultTableModel model = (DefaultTableModel) tableProducts.getModel();
        model.setRowCount(0);
        for (Product p : dao.getProducts()) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getQuantity(), p.getPrice()});
        }

        double total = dao.getTotalValue();
        lblTotalValue.setText("Łączna wartość magazynu: " + String.format("%.2f", total) + " zł");
    }

    private void clearFields() {
        txtName.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ProductForm().setVisible(true);
        });
    }
}
