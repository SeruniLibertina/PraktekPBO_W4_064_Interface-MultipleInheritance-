public class Food extends Goods implements Taxable {
    private String expiryDate;
    
    public Food(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }
    
    // Getter and Setter for expiryDate
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Food: " + name + ", Price: $" + price + ", Expires: " + expiryDate);
    }
    
    @Override
    public double calculateTax() {
        return price * 0.05; // 5% tax for food
    }
    
    @Override
    public String toString() {
        return "Food{name='" + name + "', price=" + price + ", expiryDate='" + expiryDate + "'}";
    }
}