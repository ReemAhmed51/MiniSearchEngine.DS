import java.util.ArrayList;

public class BSTNode {
    String word;
    ArrayList<Book> books;
    BSTNode left;
    BSTNode right;

    public BSTNode(String word, Book book) {
        this.word = word;
        this.books = new ArrayList<>();
        this.books.add(book);
        this.left = null;
        this.right = null;
    }

    public void addBook(Book book) {
        if (book != null && !this.books.contains(book)) {
            this.books.add(book);
        }
    }
}