public abstract class Goods {
    protected String name;
    protected double price;
    
    public Goods(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    // Abstract method to be implemented by subclasses
    public abstract void displayInfo();
    
    @Override
    public String toString() {
        return "Goods{name='" + name + "', price=" + price + "}";
    }
}