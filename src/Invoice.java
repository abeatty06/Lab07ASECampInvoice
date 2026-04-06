import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String customerName;
    private String customerAddressLine1;
    private String customerAddressLine2;
    private List<LineItem> items;

    public Invoice() {
        items = new ArrayList<>();
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerAddressLine1(String line1) {
        this.customerAddressLine1 = line1;
    }

    public void setCustomerAddressLine2(String line2) {
        this.customerAddressLine2 = line2;
    }

    public void addItem(LineItem item) {
        items.add(item);
    }

    public List<LineItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (LineItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public String formatInvoice() {
        StringBuilder sb = new StringBuilder();

        sb.append("========================================\n");
        sb.append("                 INVOICE                \n");
        sb.append("========================================\n\n");

        sb.append("Customer:\n");
        sb.append(customerName == null ? "" : customerName).append("\n");
        if (customerAddressLine1 != null && !customerAddressLine1.isEmpty()) {
            sb.append(customerAddressLine1).append("\n");
        }
        if (customerAddressLine2 != null && !customerAddressLine2.isEmpty()) {
            sb.append(customerAddressLine2).append("\n");
        }
        sb.append("\n----------------------------------------\n");
        sb.append("Line Items:\n");
        sb.append("----------------------------------------\n");

        if (items.isEmpty()) {
            sb.append("No items.\n");
        } else {
            for (LineItem item : items) {
                sb.append(item.toString()).append("\n");
            }
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("TOTAL AMOUNT DUE: $%.2f\n", getTotalAmount()));
        sb.append("========================================\n");

        return sb.toString();
    }
}
