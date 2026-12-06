import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Load books and build the search index
        String path = "data/clean_books.txt";
        ArrayList<Book> books = BookLoader.loadBooks(path);
        if (books.isEmpty()) {
            path = "../data/clean_books.txt";
            books = BookLoader.loadBooks(path);
        }

        System.out.println("Loaded books count: " + books.size());
        SearchIndex index = new SearchIndex(books);

        // 2. Initialize QueryManager, SearchHistory, and Scanner for user input
        QueryManager queryManager = new QueryManager();
        SearchHistory history = new SearchHistory();
        List<String> processedQueries = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Mini Search Engine ===");
            System.out.println("1. Add query to queue");
            System.out.println("2. Run next query from queue (Top-5)");
            System.out.println("3. Undo / Back in history");
            System.out.println("4. Forward in history");
            System.out.println("5. Show search history");
            System.out.println("6. Save & Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    // Enqueue a new search query
                    System.out.print("Enter search query: ");
                    String queryToAdd = scanner.nextLine();
                    queryManager.enqueueQuery(queryToAdd);
                    System.out.println("Queued. Waiting queries: " + queryManager.pendingCount());
                    break;

                case "2":
                    // Process the next query from the queue and perform Top-5 search
                    if (!queryManager.hasPendingQueries()) {
                        System.out.println("Queue is empty.");
                        break;
                    }

                    String currentQuery = queryManager.dequeueQuery();
                    history.addQuery(currentQuery);
                    processedQueries.add(currentQuery);

                    System.out.println("\n=== Search for: \"" + currentQuery + "\" ===");
                    ArrayList<Book> top5 = index.searchTop5(currentQuery);

                    if (top5.isEmpty()) {
                        System.out.println("No matches found.");
                    } else {
                        for (int i = 0; i < top5.size(); i++) {
                            Book b = top5.get(i);
                            System.out.println((i + 1) + ". [" + b.getId() + "] " + b.getTitle());
                        }

                        // Optional: Allow the user to pick a book from Top-5 to view details
                        System.out.print("Enter book number (1-" + top5.size() + ") for details, or 0 to skip: ");
                        String pickInput = scanner.nextLine().trim();
                        try {
                            int pick = Integer.parseInt(pickInput);
                            if (pick >= 1 && pick <= top5.size()) {
                                Book selectedBook = top5.get(pick - 1);
                                System.out.println("--- Book Details ---");
                                System.out.println("ID: " + selectedBook.getId());
                                System.out.println("Title: " + selectedBook.getTitle());
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Skipped book details.");
                        }
                    }
                    break;

                case "3":
                    // Navigate backward in history (Undo)
                    String backQuery = history.undo();
                    System.out.println(backQuery != null ? "Back to: " + backQuery : "No previous query.");
                    break;

                case "4":
                    // Navigate forward in history
                    String forwardQuery = history.forward();
                    System.out.println(forwardQuery != null ? "Forward to: " + forwardQuery : "No next query.");
                    break;

                case "5":
                    // Display all recorded search history
                    System.out.println("Search History: " + history.getAllQueries());
                    break;

                case "6":
                    // Save processed queries to file and terminate the program
                    boolean saved = queryManager.saveQueriesToFile("queries_history.txt", processedQueries);
                    System.out.println(saved ? "Saved queries to queries_history.txt" : "Failed to save queries.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

        scanner.close();
    }
}