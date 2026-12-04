import java.util.ArrayList;

// Stores loaded books and provides search functionality using TextCleaner
public class SearchIndex {
    private ArrayList<Book> books;
    private TextCleaner cleaner;

    // Initialize the search index with the list of books and a text cleaner
    public SearchIndex(ArrayList<Book> books) {
        this.books = books;
        this.cleaner = new TextCleaner();
    }

    // Search books whose normalized title contains the normalized query
    public ArrayList<Book> searchByTitle(String query) {
        ArrayList<Book> results = new ArrayList<>();

        // Normalize the user's search query
        String cleanQuery = cleaner.cleanText(query);

        // Return empty results if the query is empty after cleaning
        if (cleanQuery.isEmpty()) {
            return results;
        }

        // Check each book's cleaned title against the cleaned query
        for (Book book : books) {
            String cleanTitle = cleaner.cleanText(book.getTitle());
            if (cleanTitle.contains(cleanQuery)) {
                results.add(book);
            }
        }

        return results;
    }
}
