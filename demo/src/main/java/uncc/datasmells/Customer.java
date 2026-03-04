package uncc.datasmells;

public class Customer {

    private final String customerId;
    private final String name;
    private final String email;

    public Customer(final String customerId, final String name, final String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}