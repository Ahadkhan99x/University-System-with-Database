package model;

public class FinancialAccount {
    private Student student;
    private double balance;

    public FinancialAccount(Student student) {
        this.student = student;
        this.balance = 0.0;
    }

    public void addTransaction(String description, double amount) {
        this.balance += amount;
        // In a real app, we would log the description too
    }

    public double getBalance() {
        return balance;
    }

    public String getSummary() {
        return "Current Balance: " + balance;
    }
}