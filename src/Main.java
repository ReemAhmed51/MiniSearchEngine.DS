import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> books = BookLoader.loadBooks("data/clean_books.txt");

        System.out.println("Loaded books count: " + books.size());

        // Print first 3 books to check how each column landed
        for (int i = 0; i < Math.min(3, books.size()); i++) {
            Book b = books.get(i);
            System.out.println("--------------------------------");
            System.out.println("ID: " + b.getId());
            System.out.println("Title: " + b.getTitle());
            System.out.println("Rating: " + b.getRating());
            System.out.println("Reviews: " + b.getReviews());
            System.out.println("Pages: " + b.getPages());
            System.out.println("Type: " + b.getType());
            System.out.println("Price: " + b.getPrice());
        }
    }
}