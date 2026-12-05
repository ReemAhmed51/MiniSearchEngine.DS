import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String path = "data/clean_books.txt";
        ArrayList<Book> books = BookLoader.loadBooks(path);
        if (books.isEmpty()) {
            path = "../data/clean_books.txt";
            books = BookLoader.loadBooks(path);
        }

        System.out.println("Loaded books count: " + books.size());

        SearchIndex index = new SearchIndex(books);

        String[] testQueries = {"c++", "style", "data structures"};
        for (String query : testQueries) {
            System.out.println("\n=== Search for: \"" + query + "\" ===");
            ArrayList<Book> top5 = index.searchTop5(query);

            if (top5.isEmpty()) {
                System.out.println("No matches found.");
            } else {
                for (int i = 0; i < top5.size(); i++) {
                    Book b = top5.get(i);
                    System.out.println((i + 1) + ". [" + b.getId() + "] " + b.getTitle());
                }
            }
        }
    }
}