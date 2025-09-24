public class TestGoods {
    public static void main(String[] args) {
        // Create instances of different goods
        Food apple = new Food("Apple", 2.50, "2025-01-15");
        Toy lego = new Toy("LEGO Set", 49.99, "6-12 years");
        Book javaBook = new Book("Java Programming", 35.00, "John Doe", "978-0123456789");
        
        // Create array of goods
        Goods[] goods = {apple, lego, javaBook};
        
        System.out.println("=== GOODS INFORMATION ===");
        for (Goods good : goods) {
            good.displayInfo();
            
            // Calculate tax if the item is taxable
            if (good instanceof Taxable) {
                Taxable taxableItem = (Taxable) good;
                double tax = taxableItem.calculateTax();
                double totalPrice = good.getPrice() + tax;
                System.out.println("Tax: $" + String.format("%.2f", tax));
                System.out.println("Total Price (with tax): $" + String.format("%.2f", totalPrice));
            } else {
                System.out.println("Tax: $0.00 (Tax-free item)");
                System.out.println("Total Price: $" + String.format("%.2f", good.getPrice()));
            }
            System.out.println("----------------------------------------");
        }
        
        // Demonstrate polymorphism
        System.out.println("\n=== POLYMORPHISM DEMO ===");
        demonstratePolymorphism(goods);
    }
    
    public static void demonstratePolymorphism(Goods[] goods) {
        double totalTax = 0;
        double totalPrice = 0;
        
        for (Goods good : goods) {
            totalPrice += good.getPrice();
            if (good instanceof Taxable) {
                totalTax += ((Taxable) good).calculateTax();
            }
        }
        
        System.out.println("Total Price of all goods: $" + String.format("%.2f", totalPrice));
        System.out.println("Total Tax: $" + String.format("%.2f", totalTax));
        System.out.println("Grand Total: $" + String.format("%.2f", totalPrice + totalTax));
    }
}