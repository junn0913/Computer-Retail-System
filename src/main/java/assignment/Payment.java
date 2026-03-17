package assignment;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }
    
    public abstract String getPaymentMethod();

    public abstract boolean processPayment();
}