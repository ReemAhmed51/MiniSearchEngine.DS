import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Manages incoming search queries sequentially (FIFO) and saves query data to a file
public class QueryManager {

    private Queue<String> queryQueue;

    // Initialize an empty queue for sequential query processing
    public QueryManager() {
        this.queryQueue = new LinkedList<>();
    }

    // Add a non-empty trimmed query to the queue
    public void enqueueQuery(String query) {
        if (query != null && !query.trim().isEmpty()) {
            queryQueue.offer(query.trim());
        }
    }

    // Remove and return the oldest query waiting in the queue
    public String dequeueQuery() {
        return queryQueue.poll();
    }

    // View the next query to be processed without removing it
    public String peekNextQuery() {
        return queryQueue.peek();
    }

    // Check whether any queries are still waiting in the queue
    public boolean hasPendingQueries() {
        return !queryQueue.isEmpty();
    }

    // Return the count of queries waiting in the queue
    public int pendingCount() {
        return queryQueue.size();
    }

    // Save queries to a text file at the end of processing
    public boolean saveQueriesToFile(String filePath, List<String> queries) {

        if (filePath == null  filePath.trim().isEmpty()  queries == null) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (String query : queries) {
                writer.write(query);
                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error saving queries to file: " + e.getMessage());
            return false;
        }
    }
}