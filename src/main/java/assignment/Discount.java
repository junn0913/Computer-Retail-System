package assignment;

public class Discount {
    private static double discountRate = 0.1;
    private static double discountCap = 0.3;
    
    public static double getDiscountRate(){
        return discountRate;
    }
    
    public static double getDiscountCap(){
        return discountCap;
    }
    
    public static int getMaxPoint(double total){
        return (int)(total * discountCap * 10);
    }
    
    public static double applyDiscount(int point){
        return point * discountRate;
    }
}