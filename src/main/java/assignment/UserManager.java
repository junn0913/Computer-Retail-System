package assignment;

public class UserManager {
    private Customer[] cust;
    private static int customerCount = 0;
    private static Customer currentUser;
    private static String ADMINUSERNAME = "admin";
    private static final String ADMINPASSWORD = "admin123";

    public UserManager(int maxSize){
	this.cust = new Customer[maxSize];
    }

    public void register(String username, String password){
	cust[customerCount] = new Customer(username, password);
	customerCount++;
	System.out.println("Registration successful!\n");
    }

    public boolean isAdmin(String username, String password){
        if (username.equals(ADMINUSERNAME) && password.equals(ADMINPASSWORD)){
            return true;
        }
        return false;
    }
    
    public boolean login(String username, String password){
        boolean result = false;
	for (int i = 0; i < customerCount; i++){
	    if (username.equals(cust[i].getUsername()) && password.equals(cust[i].getPassword())){
                System.out.println("Login successful!");
                currentUser = cust[i];
                result = true;
                return result;
            }
        }
        System.out.println("Invalid username or password! Please try again.\n");
        return result;
    }
    
    public boolean validateName(String name){
        boolean result = false;
        if (name.length() < 3){
            System.out.println("The username is too short! Please try again.");
            return result;
        }
        for (int i = 0; i < customerCount; i++){
            if (cust[i] != null && name.equals(cust[i].getUsername())){
                System.out.println("The username has been taken! Please try again.");
                return result;
            }
        }
        result = true;
        return result;
    }
    
    public boolean validatePass(String pass){
        boolean result = false;
        if (pass.length() < 8){
            System.out.println("The password is too short! Please try again.");
            return result;
        }
        result = true;
        return result;
    }
    
    public boolean validateCount(){
        boolean result = true;
        if (cust.length == customerCount){
            System.out.println("\nThe number of account exceeds limit.");
            System.out.println("You are not allowed to register the account.\n");
            result = false;
            return result;
        }
        return result;
    }
    
    public static Customer getCurrentUser(){
        return currentUser;
    }
    
    public static void setCurrentUser(Customer user){
        currentUser = user;
    }
}
