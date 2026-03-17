package assignment;

import java.util.ArrayList;

public class Order {
    private int orderID;
    private CartItem[] items;
    private double total;
    private String status;
    private Payment payment;
    private Customer user;
    private static ArrayList<Order> orderList = new ArrayList<>();
    private static int nextID = 1001;
    
    public Order(CartItem[] items, double total, Payment payment, Customer user){
        this.orderID = nextID++;
        this.items = items;
        this.total = total;
        this.payment = payment;
        this.user = user;
        this.status = "Placed";
    }
    
    public int getOrderID(){
        return orderID;
    }
    
    public CartItem[] getCartItem(){
        return items;
    }
    
    public double getTotal(){
        return total;
    }
    
    public String getStatus(){
        return status;
    }
    
    public Payment getPayment(){
        return payment;
    }
    
    public Customer getUser(){
        return user;
    }
    
    public static ArrayList<Order> getOrderList(){
        return orderList;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public void requestCancellation(){
        if (status.equals("Placed")){
            status = "CancellationRequested";
            System.out.println("Cancellation request submitted. Awaiting approval.");
            System.out.println("Once your cancellation is approved,"
                    + "\nthe amount that you paid will be refunded to your payment method.");
        }
        else{
            System.out.println("Cannot request cancellation at this stage.");
        }
    }
    
    public void approveCancellation(){
        if (status.equals("CancellationRequested")){
            status = "Cancelled";
            System.out.println("Order has been cancelled.");
        }
        else{
            System.out.println("Cancellation request not found or already processed.");
        }
    }

    public void rejectCancellation() {
        if (status.equals("CancellationRequested")){
            status = "Placed";
            System.out.println("Cancellation request rejected.");
        }
        else{
            System.out.println("No cancellation request found.");
        }
    }
    
    public static void addToOrderList(Order order){
        orderList.add(order);
    }
    
    public void displayOrderDetails(){
        System.out.println("\n---------------------------------------");
        System.out.println("             ORDER DETAILS             ");
        System.out.println("---------------------------------------");
        System.out.println("Order ID: " + orderID);
        System.out.println("Status: " + status);
        System.out.printf("Total (After discount): RM %.2f\n", total);
        System.out.println("---------------------------------------");
        System.out.println("Items:");
        for (CartItem item : items) {
            if (item != null) {
                System.out.println("- " + item);
            }
        }
        System.out.println("Payment Method: " + payment.getPaymentMethod());
    }
}
