package model;

public abstract class Person {
    private String id; // Added ID for Database
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    // Abstract methods
    public abstract void register();
    public abstract boolean login(String email, String password);
    public abstract String getPermissions();
    public abstract void displayDashboard();
    
    // Helper for subclasses to implement getRole() if missing
    public String getRole() { return "Generic Person"; } 
}