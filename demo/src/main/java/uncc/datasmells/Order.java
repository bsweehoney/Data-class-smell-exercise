package uncc.datasmells;

import java.util.List;

public class Order {

    private final String orderId;
    private final Customer customer;
    private final List<Product> products;

    public Order(final String orderId,
                 final Customer customer,
                 final List<Product> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = products;
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<Product> getProducts() { return products; }

    public double calculateTotalWithTax(final double taxRate) {
        return products.stream()
                .mapToDouble(product -> product.getPriceWithTax(taxRate))
                .sum();
    }

    public void printSummary() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());

        products.forEach(product ->
                System.out.println("- " + product.getName() +
                        " $" + product.getPrice()));
    }
}