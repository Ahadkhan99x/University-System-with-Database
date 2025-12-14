package model;

public abstract class Faculty extends Person implements Teachable, Researchable, Payable {
    private String department;
    private double salary;
    private ResearchProfile researchProfile;
    private FinancialAccount account;

    public Faculty(String name, String email, String phone, String department, double salary) {
        super(name, email, phone);
        this.department = department;
        this.salary = salary;
        this.researchProfile = new ResearchProfile(this);
        this.account = new FinancialAccount(null); 
    }

    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    
    // Fix: Implement displayDashboard here so subclasses don't fail!
    @Override
    public void displayDashboard() {
        System.out.println("Faculty Dashboard: " + getName() + " [" + department + "]");
    }

    // Fix: Implement other abstract methods
    @Override
    public void register() { System.out.println("Faculty Registered."); }
    @Override
    public boolean login(String e, String p) { return true; }
    @Override
    public String getPermissions() { return "Faculty"; }
    
    @Override
    public void conductResearch(String topic) {
        System.out.println(getName() + " is researching " + topic);
    }
    @Override
    public void processPayment(double amount) {
        System.out.println("Paid: " + amount);
    }
    @Override
    public String generateInvoice() { return "Salary Slip"; }
    @Override
    public String getFinancialSummary() { return "Salary: " + salary; }
    @Override
    public double calculatePayments() { return 0.0; }
}