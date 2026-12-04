import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

//This class reads the cleaned text file and converts each line into a Book object
public class BookLoader {

    //Method that takes the file path and returns a list of all books
    public static ArrayList<Book> loadBooks(String filePath) {
        ArrayList<Book> books = new ArrayList<>();

        //Try-with-resources opens the file and closes it automatically when done
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int id = 0; //Give each book a unique ID starting from 0

            //Read the file line by line until the end (null)
            while ((line = br.readLine()) != null) {
                //Split the line into 7 parts using "|" as the separator
                String[] parts = line.split("\\|");

                //Make sure the line has all 7 columns before creating a Book
                if (parts.length == 7) {
                    Book book = new Book(
                        id++,      //Assign current id, then increment it for the next book
                        parts[0],  //rating
                        parts[1],  //reviews
                        parts[2],  //title
                        parts[3],  //description
                        parts[4],  //pages
                        parts[5],  //type
                        parts[6]   //price
                    );
                    books.add(book); //Add the new Book object to our list
                }
            }
        } catch (IOException e) {
            //Print an error message if the file is missing or cannot be read
            System.out.println("Error reading file: " + e.getMessage());
        }

        return books; //Return the full list of books
    }
}