import java.util.ArrayList;

// BST-based Inverted Index over book titles with Top-5 ranking
public class SearchIndex {
    private BSTNode root;
    private TextCleaner cleaner;

    // Build the BST inverted index from the loaded books
    public SearchIndex(ArrayList<Book> books) {
        this.root = null;
        this.cleaner = new TextCleaner();

        if (books != null) {
            for (Book book : books) {
                if (book != null && book.getTitle() != null) {
                    indexTitle(book);
                }
            }
        }
    }

    // Extract words from a book's normalized title and insert them into the BST
    private void indexTitle(Book book) {
        String cleanTitle = cleaner.cleanText(book.getTitle());
        if (cleanTitle.isEmpty()) {
            return;
        }

        String[] words = cleanTitle.split("\\s+");
        for (String word : words) {
            if (!word.isEmpty()) {
                root = insert(root, word, book);
            }
        }
    }

    // Insert (word -> book) into the BST; add book if word already exists
    private BSTNode insert(BSTNode node, String word, Book book) {
        if (node == null) {
            return new BSTNode(word, book);
        }

        int cmp = word.compareTo(node.word);
        if (cmp < 0) {
            node.left = insert(node.left, word, book);
        } else if (cmp > 0) {
            node.right = insert(node.right, word, book);
        } else {
            node.addBook(book);
        }

        return node;
    }

    // Search for a single normalized word in the BST
    private BSTNode findNode(BSTNode node, String word) {
        if (node == null) {
            return null;
        }

        int cmp = word.compareTo(node.word);
        if (cmp < 0) {
            return findNode(node.left, word);
        } else if (cmp > 0) {
            return findNode(node.right, word);
        } else {
            return node;
        }
    }

    // Return up to Top-5 matching books ranked by how many query words match their title
    public ArrayList<Book> searchTop5(String query) {
        ArrayList<Book> top5 = new ArrayList<>();
        String cleanQuery = cleaner.cleanText(query);

        if (cleanQuery.isEmpty()) {
            return top5;
        }

        String[] queryWords = cleanQuery.split("\\s+");
        ArrayList<Book> candidates = new ArrayList<>();
        ArrayList<Integer> scores = new ArrayList<>();

        for (String word : queryWords) {
            if (word.isEmpty()) {
                continue;
            }

            BSTNode found = findNode(root, word);
            if (found != null) {
                for (Book book : found.books) {
                    int idx = candidates.indexOf(book);
                    if (idx == -1) {
                        candidates.add(book);
                        scores.add(1);
                    } else {
                        scores.set(idx, scores.get(idx) + 1);
                    }
                }
            }
        }

        // Sort candidates by score descending (simple selection sort using ArrayList)
        for (int i = 0; i < candidates.size(); i++) {
            int maxIdx = i;
            for (int j = i + 1; j < candidates.size(); j++) {
                if (scores.get(j) > scores.get(maxIdx)) {
                    maxIdx = j;
                }
            }
            if (maxIdx != i) {
                Book tempBook = candidates.get(i);
                candidates.set(i, candidates.get(maxIdx));
                candidates.set(maxIdx, tempBook);

                int tempScore = scores.get(i);
                scores.set(i, scores.get(maxIdx));
                scores.set(maxIdx, tempScore);
            }
        }

        int limit = Math.min(5, candidates.size());
        for (int i = 0; i < limit; i++) {
            top5.add(candidates.get(i));
        }

        return top5;
    }
}