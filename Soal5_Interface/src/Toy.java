public class Toy extends Goods implements Taxable {
    private String ageGroup;
    
    public Toy(String name, double price, String ageGroup) {
        super(name, price);
        this.ageGroup = ageGroup;
    }
    
    // Getter and Setter for ageGroup
    public String getAgeGroup() {
        return ageGroup;
    }
    
    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Toy: " + name + ", Price: $" + price + ", Age Group: " + ageGroup);
    }
    
    @Override
    public double calculateTax() {
        return price * 0.10; // 10% tax for toys
    }
    
    @Override
    public String toString() {
        return "Toy{name='" + name + "', price=" + price + ", ageGroup='" + ageGroup + "'}";
    }
}