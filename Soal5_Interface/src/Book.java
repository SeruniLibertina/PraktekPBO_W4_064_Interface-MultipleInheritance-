public class Book extends Goods implements Taxable {
    private String author;
    private String isbn;
    
    public Book(String name, double price, String author, String isbn) {
        super(name, price);
        this.author = author;
        this.isbn = isbn;
    }
    
    // Getter and Setter methods
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Book: " + name + ", Price: $" + price + ", Author: " + author + ", ISBN: " + isbn);
    }
    
    @Override
    public double calculateTax() {
        return 0.0; // Books are tax-free
    }
    
    @Override
    public String toString() {
        return "Book{name='" + name + "', price=" + price + ", author='" + author + "', isbn='" + isbn + "'}";
    }
}