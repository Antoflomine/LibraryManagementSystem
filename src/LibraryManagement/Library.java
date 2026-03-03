package LibraryManagement;

public class Library {
    private static int idCounter = 1;   // starting ID

    private int id;
    private String bookName;
    private String author;
    private int quantity;

    public Library(String bookName, String author, int quantity) {
        this.id = idCounter++;
        this.bookName = bookName;
        this.author = author;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

  
    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void reduceQuantity(int q) {
        quantity -= q;
    }

    public void display() {
        System.out.println("Id: " + id + "\t" + " | Name: " + bookName + "\t" + " | Author: " + author + "\t" + " | Available: " + quantity);
    }
}