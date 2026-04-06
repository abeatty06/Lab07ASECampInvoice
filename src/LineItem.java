public class LineItem {
    private Product product;
    private int quantity;

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return product.getUnitPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format(
                "%-20s  Qty: %3d  Unit: $%7.2f  Line Total: $%8.2f",
                product.getName(),
                quantity,
                product.getUnitPrice(),
                getTotal()
        );
    }
}
