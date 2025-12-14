package model;

public abstract class Staff extends Person implements Payable {
    private String role;
    private double salary;
    private FinancialAccount account; // For payments

    public Staff(String name, String email, String phone, String role, double salary) {
        super(name, email, phone);
        this.role = role;
        this.salary = salary;
        this.account = new FinancialAccount(null); // Simplified
    }

    public abstract String getRole();

    @Override
    public void processPayment(double amount) {
        account.addTransaction("SALARY", amount);
        System.out.println("Staff " + getName() + " received salary: " + amount);
    }

    @Override
    public String generateInvoice() {
        return "Payslip for " + getName() + ": " + salary;
    }
    
    // Required implementations from Person
    @Override
    public void register() { System.out.println("Staff " + getName() + " registered."); }
    
    @Override
    public boolean login(String email, String password) { return getEmail().equals(email); }

    @Override
    public String getPermissions() { return "STAFF_ACCESS"; }
    
    @Override
    public void displayDashboard() { System.out.println("Staff Dashboard: " + getName()); }

    // Required from Payable
    @Override
    public String getFinancialSummary() { return account.getSummary(); }
    
    @Override
    public double calculatePayments() { return 0.0; } // Staff get paid, they don't pay
}