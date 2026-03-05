package uncc.datasmells;

public class Customer {

    private String id;
    private String name;
    private String email;

    public Customer(String id, String name, String email) {
        if (id == null || id.isBlank())    throw new IllegalArgumentException("Customer ID cannot be empty");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        if (!isValidEmail(email))           throw new IllegalArgumentException("Invalid email: " + email);

        this.id = id;
        this.name = name;
        this.email = email;
    }


    public String getDisplayName() {
        return name + " <" + email + ">";
    }

    public boolean hasSameDomain(Customer other) {
        return this.getEmailDomain().equalsIgnoreCase(other.getEmailDomain());
    }

    public void updateEmail(String newEmail) {
        if (!isValidEmail(newEmail)) throw new IllegalArgumentException("Invalid email: " + newEmail);
        this.email = newEmail;
    }

    public void updateName(String newName) {
        if (newName == null || newName.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = newName;
    }


    private String getEmailDomain() {
        return email.substring(email.indexOf('@') + 1);
    }

    private static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.indexOf('@') < email.length() - 1;
    }


    public String getId()    { return id; }
    public String getName()  { return name; }
    public String getEmail() { return email; }
}
