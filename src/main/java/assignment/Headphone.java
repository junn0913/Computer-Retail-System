package assignment;

public class Headphone extends Accessory {
    private boolean hasMic;

    public Headphone(String name, double price, int stockQuantity, String color, boolean isWireless, boolean hasMic) {
        super(name, price, stockQuantity, color, isWireless);
        this.hasMic = hasMic;
    }

    public Headphone(Product other){
        super(other);
    }
    
    public boolean gethasMic() {
        return hasMic;
    }
    
    public void setHasMic(boolean hasMic){
        this.hasMic = hasMic;
        System.out.println("Microphone capability updated.");
    }

    @Override
    public String getCategory(){
        return "Headphone";
    }
    
    @Override
    public String toString() {
        return String.format("%s %s", super.toString(), hasMic ? "Yes" : "No");
    }
}