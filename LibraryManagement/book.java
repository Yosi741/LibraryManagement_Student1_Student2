public class book {
    private String title;
    private String author;
    private double price;
    private boolean available;

    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
    }
    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("You have borrowed the book: " + title);
        } else {
            System.out.println("Sorry, the book is not available.");
        }
    }
    public void returnBook() {
        available = true;
        System.out.println("You have returned the book: " + title);
    }
}
