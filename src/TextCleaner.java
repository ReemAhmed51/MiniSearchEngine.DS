// Cleans and normalizes text before indexing or searching
public class TextCleaner {

    // Converts text to lowercase and removes extra symbols and spaces
    public String cleanText(String text) {
        // Return empty string if input is null to avoid errors
        if (text == null) {
            return "";
        }

        // Convert all letters to lowercase for consistent matching
        String cleaned = text.toLowerCase();

        // Replace punctuation and special characters with a space
        cleaned = cleaned.replaceAll("[^a-z0-9\\s]", " ");

        // Remove leading/trailing spaces and collapse multiple spaces into one
        cleaned = cleaned.trim().replaceAll("\\s+", " ");

        return cleaned;
    }
}
