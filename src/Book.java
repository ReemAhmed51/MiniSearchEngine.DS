//represents a single book and hold its details
public class Book{
    //private so it cannot be changed directly
    private int id;
    private String rating;
    private String reviews;
    private String title;
    private String description;
    private String pages;
    private String type;
    private String price;

    //Constructor for the class Book to fill the fields of any new Book object
    public Book(int id, String rating, String reviews, String title,
                String description, String pages, String type, String price){
        //the right side is thr input value
        this.id = id;
        this.rating = rating;
        this.reviews = reviews;
        this.title = title;
        this.description = description;
        this.pages = pages;
        this.type = type;
        this.price = price;
    }

    //so other classes can read or print the variables but without changing its value
    public int getId() {
        return id;
    }

    public String getRating() {
        return rating;
    }

    public String getReviews() {
        return reviews;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPages() {
        return pages;
    }

    public String getType() {
        return type;
    }

    public String getPrice() {
        return price;
    }
}
