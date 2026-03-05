package uncc.datasmells;

public class Product {

    private final String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        if (id == null || id.isBlank())     throw new IllegalArgumentException("Product ID cannot be empty");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name cannot be empty");
        if (price < 0)                      throw new IllegalArgumentException("Price cannot be negative");

        this.id    = id;
        this.name  = name;
        this.price = price;
    }


    public double applyDiscount(double discountRate) {
        if (discountRate < 0.0 || discountRate > 1.0)
            throw new IllegalArgumentException("Discount rate must be between 0.0 and 1.0");
        return price * (1 - discountRate);
    }

    public boolean isAffordable(double budget) {
        return price <= budget;
    }

    public String getDisplayLabel() {
        return String.format("[%s] %s - $%.2f", id, name, price);
    }

    public void updatePrice(double newPrice) {
        if (newPrice < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = newPrice;
    }

    public void updateName(String newName) {
        if (newName == null || newName.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = newName;
    }


    public String getId()    { return id; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
}