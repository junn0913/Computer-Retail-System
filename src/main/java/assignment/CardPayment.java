package assignment;

public class CardPayment extends Payment {
    private String cardNumber;
    private String expiryDate;
    private String cvv;
    
    public CardPayment(double amount, String cardNumber, String expiryDate, String cvv){
        super(amount);
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
    
    public boolean validateCardNumber(){
        if (cardNumber.length() != 16){
            return false;
        }
        for (char c : cardNumber.toCharArray()){
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
    
    public boolean validateExpiryDate(){
        if (expiryDate.length() != 5 || expiryDate.charAt(2) != '/'){
            return false;
        }
        String[] parts = expiryDate.split("/");
        if (parts.length != 2) {
            return false;
        }
        try {
            int month = Integer.parseInt(parts[0]);
            int year = Integer.parseInt(parts[1]);
            if (month < 1 || month > 12) {
                return false;
            }
            if (year < 0 || year > 99) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }
    
    public boolean validateCVV(){
        if (cvv.length() != 3){
            return false;
        }
        for (char c : cvv.toCharArray()){
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
    
    public boolean authentication(){
        return cardNumber.equals("1234567890123456") && expiryDate.equals("12/29") && cvv.equals("123");
    }
    
    @Override
    public String getPaymentMethod(){
        return "Debit Card";
    }
    
    @Override
    public boolean processPayment() {
        if (authentication()){
            System.out.printf("\nPaying RM %.2f with Debit Card.\n", amount);
            System.out.println("Payment successful.");
            return true;
        }
        else{
            System.out.println("Authentication failed. Payment unsuccessful.");
            return false;
        }
    }
}
