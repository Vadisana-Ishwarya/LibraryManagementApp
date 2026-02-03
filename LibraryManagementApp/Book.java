public class Book {
    int id;
    String isbn;
    String title;
    String author;
    int quantity;

    public Book(int id, String isbn, String title, String author, int quantity) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println(id + "\t" + isbn + "\t" + title + "\t" + author + "\t" + quantity);
    }
}
