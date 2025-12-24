import java.time.LocalDateTime;

/**
 * Represents a physical book in the library.
 * Extends the Book class and includes information such as shelf location, 
 * availability, and reservation/renewal rules for physical books.
 */
public class PhysicalBook extends Book {
    private String shelfLocation;  // Location of the physical book in the library

    
    /**
     * Constructs a new PhysicalBook object.
     * 
     * @param title the title of the physical book
     * @param description a description of the book
     * @param author the author of the book
     * @param isbn the ISBN of the book
     * @param shelfLocation the location of the book on the shelf
     * @param dueDate the due date for the book's return
     * @param library the library where the book is located
     * @param year the publication year of the book
     * @param rules the rules for borrowing the book
     * @param genre the genre of the book
     */
    // Constructor
    public PhysicalBook(String title, String description, String author, String isbn, String shelfLocation, LocalDateTime dueDate, Library library, int year, PhysicalBookRules rules, String genre) {
        super(title, description, author, isbn, library, rules, year, dueDate, genre);  
        this.shelfLocation = shelfLocation;
    }

    
    /**
     * Determines if the physical book can be reserved by the user.
     * 
     * @param user the user attempting to reserve the book
     * @return true if the book is available for reservation, false otherwise
     */
    @Override
    public boolean canBeReserved(User user) {
        // Physical books can be reserved if they are available
        return isAvailable();
    }

    /**
     * Determines if the physical book can be renewed by the user.
     * 
     * @param user the user attempting to renew the book
     * @return true if the book can be renewed (only by professors), false otherwise
     */
    @Override
    public boolean canBeRenewed(User user) {
        // Physical books can only be renewed by professors
        return user instanceof Professor;
    }

    
    /**
     * Gets the shelf location of the physical book in the library.
     * 
     * @return the shelf location of the book
     */
    // Getter and setter for shelf location
    public String getShelfLocation() {
        return shelfLocation;
    }

    

    /**
     * Sets the shelf location of the physical book in the library.
     * 
     * @param shelfLocation the new shelf location to set
     */
    public void setShelfLocation(String shelfLocation) {
        this.shelfLocation = shelfLocation;
    }
    
    
    /**
     * Returns a string representation of the PhysicalBook object.
     * 
     * @return a string describing the physical book's attributes
     */
    public String toString() {
        return "Physical Book - " +
                "title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", author='" + getAuthor() + '\'' +
                ", isbn='" + getIsbn() + '\'' +
                ", shelf='" + shelfLocation + '\'' +
                ", dueDate=" + getDueDate() +
                ", library=" + getLibrary().getName() +
                ", year=" + getPublicationYear() +
                ", rules=" + getRules().toString() +
                '}';
    }
}
