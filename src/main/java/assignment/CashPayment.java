package assignment;

public class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public String getPaymentMethod(){
        return "Cash";
    }
    
    @Override
    public boolean processPayment() {
        System.out.printf("\nPaying RM %.2f with Cash.\n", amount);
        System.out.println("Payment successful.");
        return true;
    }
}
