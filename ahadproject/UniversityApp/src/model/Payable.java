package model;

public interface Payable {
    void processPayment(double amount);
    String generateInvoice();
    String getFinancialSummary();
    double calculatePayments();
}