package uncc.datasmells;

import java.util.List;

public class Order {

    private String orderId;
    private Customer customer;
    private List<Product> products;

    public Order(String orderId, Customer customer, List<Product> products) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }

        this.orderId = orderId;
        this.customer = customer;
        this.products = products;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public double calculateTotal() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    public int getProductCount() {
        return products.size();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean containsProduct(Product product) {
        return products.contains(product);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public String generateSummary() {
        return "Order " + orderId +
                " for " + customer.getName() +
                " contains " + getProductCount() +
                " products. Total: $" + calculateTotal();
    }
}