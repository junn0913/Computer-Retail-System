package assignment;

public class TnGPayment extends Payment {
    private String phoneNumber;
    private String pin;
    
    public TnGPayment(double amount, String phoneNumber, String pin){
        super(amount);
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }
    
    public boolean validatePhoneNumber(){
        if (phoneNumber.length() != 10 && phoneNumber.length() != 11){
            return false;
        }
        for (char c : phoneNumber.toCharArray()){
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
    
    public boolean validatePin(){
        if (pin.length() != 6){
            return false;
        }
        for (char c : pin.toCharArray()){
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
    
    public boolean authentication(){
        return phoneNumber.equals("0123456789") && pin.equals("123456");
    }
    
    @Override
    public String getPaymentMethod(){
        return "Touch 'n Go";
    }
    
    @Override
    public boolean processPayment() {
        if (authentication()){
            System.out.printf("\nPaying RM %.2f with Touch'n Go.\n", amount);
            System.out.println("Payment successful.");
            return true;
        }
        else{
            System.out.println("Authentication failed. Payment unsuccessful.");
            return false;
        }
    }
}
