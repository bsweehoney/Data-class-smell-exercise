package uncc.datasmells;

public class Product {

    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid discount percentage");
        }
        price -= price * percent / 100;
    }

    public void increasePrice(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Increase amount must be positive");
        }
        price += amount;
    }

    public boolean isExpensive() {
        return price > 1000;
    }

    public String getDisplayInfo() {
        return name + " ($" + price + ")";
    }
}