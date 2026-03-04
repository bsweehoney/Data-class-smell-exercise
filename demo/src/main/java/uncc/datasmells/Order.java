package uncc.datasmells;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private String orderId;
    private Customer customer;
    private List<Product> products;

    public Order(String orderId, Customer customer, List<Product> products) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (products == null) {
            throw new IllegalArgumentException("Products cannot be null");
        }

        this.orderId = orderId.trim();
        this.customer = customer;
        this.products = new ArrayList<>(products);
    }

    public String getOrderId() { 
        return orderId; 
    }

    public Customer getCustomer() { 
        return customer; 
    }

    public List<Product> getProducts() { 
        return products; 
    }
    public int getItemCount() {
        return products.size();
    }

    public double calculateSubtotal() {
        double subtotal = 0.0;
        for (final Product product : products) {
            subtotal += product.getPrice();
        }
        return subtotal;
    }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', items=" + getItemCount() + "}";
    }
}