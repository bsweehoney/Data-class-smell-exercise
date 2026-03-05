package uncc.datasmells;

import java.util.Collections;
import java.util.List;

public class Order {

    private final String orderId;
    private Customer customer;
    private List<Product> products;

    public Order(String orderId, Customer customer, List<Product> products) {
        if (orderId == null || orderId.isBlank()) throw new IllegalArgumentException("Order ID cannot be empty");
        if (customer == null)                     throw new IllegalArgumentException("Customer cannot be null");
        if (products == null || products.isEmpty()) throw new IllegalArgumentException("Order must have at least one product");

        this.orderId   = orderId;
        this.customer  = customer;
        this.products  = products;
    }


    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public int getProductCount() {
        return products.size();
    }

    public boolean containsProduct(String productId) {
        return products.stream().anyMatch(p -> p.getId().equals(productId));
    }

    public void addProduct(Product product) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null");
        products.add(product);
    }

    public void removeProduct(String productId) {
        boolean removed = products.removeIf(p -> p.getId().equals(productId));
        if (!removed) throw new IllegalArgumentException("Product not found: " + productId);
        if (products.isEmpty()) throw new IllegalStateException("Order must have at least one product");
    }

    public void reassignCustomer(Customer newCustomer) {
        if (newCustomer == null) throw new IllegalArgumentException("Customer cannot be null");
        this.customer = newCustomer;
    }

    public String getSummary() {
        return String.format("Order[%s] | Customer: %s | Items: %d | Total: $%.2f",
                orderId, customer.getName(), getProductCount(), calculateTotal());
    }


    public String getOrderId()          { return orderId; }
    public Customer getCustomer()       { return customer; }
    public List<Product> getProducts()  { return Collections.unmodifiableList(products); }
}