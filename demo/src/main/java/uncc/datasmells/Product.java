package uncc.datasmells;

public class Product {

    private final String id;
    private String name;
    private double price;

    public Product(final String id, final String name, final double price) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be empty");
        }
        this.id = id.trim();
        rename(name);
        changePrice(price);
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

    public void rename(final String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        this.name = name.trim();
    }

    public void changePrice(final double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        this.price = price;
    }
 
    public boolean isFree() {
        return price == 0.0;
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', price=" + price + "}";
    }
}