import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

// Manages search history with Undo, Back, and Forward navigation using two Stacks
public class SearchHistory {
    private Stack<String> backStack;
    private Stack<String> forwardStack;

    // Initialize empty stacks for back and forward navigation
    public SearchHistory() {
        this.backStack = new Stack<>();
        this.forwardStack = new Stack<>();
    }

    // Add a new query and clear forward history because a new branch started
    public void addQuery(String query) {
        if (query != null && !query.trim().isEmpty()) {
            backStack.push(query.trim());
            forwardStack.clear();
        }
    }

    // Move one step backward (Undo) and save the query in forwardStack
    public String back() {
        if (backStack.isEmpty()) {
            return null;
        }
        String query = backStack.pop();
        forwardStack.push(query);
        return query;
    }

    // Shortcut method for undo operations
    public String undo() {
        return back();
    }

    // Move one step forward to a previously undone query
    public String forward() {
        if (forwardStack.isEmpty()) {
            return null;
        }
        String query = forwardStack.pop();
        backStack.push(query);
        return query;
    }

    // Return the latest query without removing it
    public String peekLastQuery() {
        if (backStack.isEmpty()) {
            return null;
        }
        return backStack.peek();
    }

    // Check if back navigation is available
    public boolean canGoBack() {
        return !backStack.isEmpty();
    }

    // Check if forward navigation is available
    public boolean canGoForward() {
        return !forwardStack.isEmpty();
    }

    // Return all current queries in history
    public List<String> getAllQueries() {
        return new LinkedList<>(backStack);
    }
}