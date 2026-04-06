import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvoiceFrame extends JFrame {

    private JTextField txtCustomerName;
    private JTextField txtAddressLine1;
    private JTextField txtAddressLine2;

    private JTextField txtProductName;
    private JTextField txtUnitPrice;
    private JTextField txtQuantity;

    private JTextArea txtInvoiceDisplay;

    private Invoice invoice;

    public InvoiceFrame() {
        super("Lab07A_Invoice");

        invoice = new Invoice();
        createComponents();
        layoutComponents();
        registerListeners();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    private void createComponents() {
        txtCustomerName = new JTextField(20);
        txtAddressLine1 = new JTextField(20);
        txtAddressLine2 = new JTextField(20);

        txtProductName = new JTextField(15);
        txtUnitPrice = new JTextField(8);
        txtQuantity = new JTextField(5);

        txtInvoiceDisplay = new JTextArea();
        txtInvoiceDisplay.setEditable(false);
        txtInvoiceDisplay.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }

    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        // Customer panel
        JPanel customerPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Address"));

        customerPanel.add(new JLabel("Name:"));
        customerPanel.add(txtCustomerName);
        customerPanel.add(new JLabel("Address Line 1:"));
        customerPanel.add(txtAddressLine1);
        customerPanel.add(new JLabel("Address Line 2:"));
        customerPanel.add(txtAddressLine2);

        // Line item panel
        JPanel itemPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        itemPanel.setBorder(BorderFactory.createTitledBorder("Line Item"));

        itemPanel.add(new JLabel("Product Name:"));
        itemPanel.add(txtProductName);
        itemPanel.add(new JLabel("Unit Price:"));
        itemPanel.add(txtUnitPrice);

        itemPanel.add(new JLabel("Quantity:"));
        itemPanel.add(txtQuantity);

        JButton btnAddItem = new JButton("Add Line Item");
        JButton btnShowInvoice = new JButton("Show Invoice");

        itemPanel.add(btnAddItem);
        itemPanel.add(btnShowInvoice);

        // Display area
        JScrollPane scrollPane = new JScrollPane(txtInvoiceDisplay);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Invoice Display"));

        // Add to main panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(customerPanel, BorderLayout.NORTH);
        topPanel.add(itemPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Store buttons as client properties so we can access them in listeners
        btnAddItem.putClientProperty("action", "addItem");
        btnShowInvoice.putClientProperty("action", "showInvoice");

        // Attach a shared listener
        ActionListener buttonListener = new ButtonListener();
        btnAddItem.addActionListener(buttonListener);
        btnShowInvoice.addActionListener(buttonListener);

        setContentPane(mainPanel);
    }

    private void registerListeners() {
        // All button logic is in ButtonListener inner class
    }

    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();
            if (!(src instanceof JButton)) return;

            JButton btn = (JButton) src;
            String action = (String) btn.getClientProperty("action");

            if ("addItem".equals(action)) {
                handleAddItem();
            } else if ("showInvoice".equals(action)) {
                handleShowInvoice();
            }
        }
    }

    private void handleAddItem() {
        String productName = txtProductName.getText().trim();
        String unitPriceText = txtUnitPrice.getText().trim();
        String quantityText = txtQuantity.getText().trim();

        if (productName.isEmpty() || unitPriceText.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter product name, unit price, and quantity.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double unitPrice = Double.parseDouble(unitPriceText);
            int quantity = Integer.parseInt(quantityText);

            if (unitPrice < 0 || quantity <= 0) {
                throw new NumberFormatException();
            }

            Product product = new Product(productName, unitPrice);
            LineItem item = new LineItem(product, quantity);
            invoice.addItem(item);

            // Clear line item fields for next entry
            txtProductName.setText("");
            txtUnitPrice.setText("");
            txtQuantity.setText("");

            JOptionPane.showMessageDialog(this,
                    "Line item added.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Unit price must be a positive number and quantity must be a positive integer.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleShowInvoice() {
        invoice.setCustomerName(txtCustomerName.getText().trim());
        invoice.setCustomerAddressLine1(txtAddressLine1.getText().trim());
        invoice.setCustomerAddressLine2(txtAddressLine2.getText().trim());

        String formatted = invoice.formatInvoice();
        txtInvoiceDisplay.setText(formatted);

        // Also print to console if you want:
        System.out.println(formatted);
    }
}
