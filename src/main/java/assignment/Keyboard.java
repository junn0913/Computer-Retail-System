package assignment;

public class Keyboard extends Accessory {
    private String type;

    public Keyboard(String name, double price, int stockQuantity, String color, boolean isWireless, String type) {
        super(name, price, stockQuantity, color, isWireless);
        this.type = type;
    }
    
    public Keyboard(Product other){
        super(other);
    }

    public String getType() {
        return type;
    }

    public void setType(String type){
        this.type = type;
        System.out.println("Keyboard type updated.");
    }
    
    @Override
    public String getCategory(){
        return "Keyboard";
    }
    
    @Override
    public String toString() {
        return String.format("%s  %-10s", super.toString(), type);
    }
}
