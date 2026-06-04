public class Book {
    String bookId;
    String title;
    int quantity;

    Book(String bookId, String title, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.quantity = quantity;
    }

    void display() {
        System.out.println(bookId + " - " + title + " | Qty: " + quantity);
    }
}
