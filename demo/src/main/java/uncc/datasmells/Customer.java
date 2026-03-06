package uncc.datasmells;

public class Customer {

    private String id;
    private String name;
    private String email;

    public Customer(String id, String name, String email) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }

        this.id = id;
        changeName(name);
        changeEmail(email);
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

    public void changeName(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = newName;
    }

    public void changeEmail(String newEmail) {
        if (newEmail == null || !newEmail.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = newEmail;
    }

    public boolean hasValidEmail() {
        return email != null && email.contains("@");
    }

    public String getContactInfo() {
        return name + " <" + email + ">";
    }
}