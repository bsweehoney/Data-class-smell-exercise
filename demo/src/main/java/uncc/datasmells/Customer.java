package uncc.datasmells;

public class Customer {

    private final String id;
    private String name;
    private String email;

    public Customer(final String id, final String name, final String email) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        this.id = id.trim(); 
        updateName(name);
        updateEmail(email);
    }

    public String getId() { 
        return id; 
    }

    public String getName() { 
        return name; 
    }

    public String getEmail() { 
        return email; 
    }
    public void updateName(final String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        this.name = name.trim();
    }

    public void updateEmail(final String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email.trim();
    }

    public String getContactInfo() {
        return name + " <" + email + ">";
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "', email='" + email + "'}";
    }
}