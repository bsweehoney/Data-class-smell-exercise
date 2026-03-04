package uncc.datasmells;

import java.util.Arrays;

public class Application {

    private Application() { }

    public static void main(final String[] args) {

        final Customer customer =
                new Customer("C001", "Alice", "alice@email.com");

        final Product laptop =
                new Product("P001", "Laptop", 1200.0);

        final Product mouse =
                new Product("P002", "Mouse", 25.0);

        final Order order =
                new Order("O1001", customer, Arrays.asList(laptop, mouse));

        final Invoice invoice =
                new Invoice("INV-01", order, 0.10, 50.0);

        order.printSummary();
        System.out.println("Order Total: $" + order.calculateTotal());

        invoice.printSummary();
    }
}