package assignment;

import java.util.ArrayList;

public class Customer {
    private String username;
    private String password;
    private int loyaltyPoint;
    private Cart cart;
    private ArrayList<Order> orderHistory = new ArrayList<>();

    public Customer(String username, String password) {
        this.username = username;
        this.password = password;
        this.loyaltyPoint = 0;
        this.cart = new Cart();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getLoyaltyPoint() {
        return loyaltyPoint;
    }
    
    public Cart getCart(){
        return cart;
    }

    public void redeemLoyaltyPoint(int point){
        loyaltyPoint -= point;
    }
    
    public void addLoyaltyPoint(int amount) {
        loyaltyPoint += (int)amount;
        System.out.println("You earned " + (int)amount + " loyalty points!");
        System.out.println("Currrent points: " + loyaltyPoint);
    }
    
    public void addOrder(Order order) {
        orderHistory.add(order);
    }
    
    public ArrayList<Order> getOrderHistory() {
        return orderHistory;
    }
}
