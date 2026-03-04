package uncc.datasmells;

public class Product {

    private final String productId;
    private final String name;
    private final double price;

    public Product(final String productId, final String name, final double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double calculateTax(double taxRate) {
        return price * taxRate;
    }
    public double getPriceWithTax(final double taxRate) {
        return price + calculateTax(taxRate);
    }
}