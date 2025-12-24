import java.util.LinkedList;
//import java.util.Queue;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The `Book` class represents an abstract library resource that extends `LibraryResource`.
 * It models the properties and behaviors of a book in the library system, including
 * reservation, borrowing, and waiting list functionality.
 */
public abstract class Book extends LibraryResource {
    private String description;
    private String author;
    private String isbn;
    private boolean available;
    private String genre;
   // private Queue<User> waitingList;  // Waiting list for reservations
    private int publicationYear;
    private Library library;
    private boolean isBorrowed;
    private List<ReservationRecord> reservationRecords;
   

    /**
     * Constructs a new `Book` instance with the specified details.
     *
     * @param title       the title of the book
     * @param description a brief description of the book
     * @param author      the author of the book
     * @param isbn        the unique ISBN of the book
     * @param library     the library that owns the book
     * @param rules       the rules governing the book's usage
     * @param year        the publication year of the book
     * @param dueDate     the due date for returning the book
     * @param genre       the genre of the book
     */
    public Book(String title, String description, String author, String isbn, Library library, Rules rules, int year, LocalDateTime dueDate, String genre) {
        super(title, true, rules, dueDate); // Calling the super constructor
        this.description = description;
        this.author = author;
        this.isbn = isbn;
        this.available = true; // Default to available
      //  this.waitingList = new LinkedList<>();
        this.library = library;
        this.publicationYear = year;
        this.reservationRecords = new ArrayList<>();
        this.genre= genre;
        
    }
    
    /**
     * Displays detailed information about the book.
     */
    public void showBookDetails() {
        System.out.println("Book Details:");
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Publication Year: " + getPublicationYear());
        System.out.println("Genre: " + getGenre());
        System.out.println("Availability: " + (isAvailable() ? "Available" : "Not Available"));
        System.out.println("Rules: " + getRules().getClass().getSimpleName());
    }
    

    /**
     * Adds a reservation record for the book.
     *
     * @param user             the user reserving the book
     * @param reservationTime  the time of the reservation
     * @param dueDate          the due date for the reservation
     */
    public void addReservationRecord(User user, LocalDateTime reservationTime, LocalDateTime dueDate) {
        ReservationRecord record = new ReservationRecord(this, reservationTime, dueDate);
        reservationRecords.add(record);
    }
    
    /**
     * Checks if the book is overdue.
     *
     * @return `true` if the book is overdue; `false` otherwise
     */
    public boolean isLate() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        if (getDueDate() != null && currentDateTime.isAfter(getDueDate())) {
            return true; // Book is returned late
        }
        return false; // Book is returned on time
    }

    
    /**
     * Gets the queue of users waiting for the book.
     *
     * @return the waiting list as a `Queue` of `User`
     */
    /*public Queue<User> getWaitingList() {
        return waitingList;
    }*/

    /**
     * Gets the list of reservation records for the book.
     *
     * @return a list of `ReservationRecord`
     */
    public List<ReservationRecord> getReservationRecords() {
        return reservationRecords;
    }

    /**
     * Removes a specified user from the waiting list for the book.
     * This method can be used when the user is notified that the resource is available.
     *
     * @param user the user to remove from the waiting list
     */
    /*public void removeFromWaitingList(User user) {
        waitingList.remove(user);
    }*/
    


    /**
     * Retrieves the due date for returning the book.
     * This method delegates to the superclass to fetch the due date.
     *
     * @return the due date of the book, or `null` if no due date is set
     */
    public LocalDateTime getDueDate() {
        return super.getDueDate(); 
    }

    /**
     * Gets the library that owns the book.
     *
     * @return the library instance
     */
    public Library getLibrary() {
        return library;
    }

    /**
     * Sets whether the book is borrowed.
     *
     * @param b `true` if the book is borrowed; `false` otherwise
     */
    public void setBorrowed(boolean b)
    {
    	isBorrowed = b;
    }
    
    /**
     * Determines whether the specified user can access the book.
     * This method overrides the superclass method to check access control 
     * using the library's access rules.
     *
     * @param user the user requesting access
     * @return `true` if the user can access the book; `false` otherwise
     */
    @Override
    public boolean canAccess(User user) {
        return library.canUserAccessLibrary(user);  
    }

    /**
     * Adds a user to the waiting list for the book.
     *
     * @param user the user to add to the waiting list
     */
  /*  public void addToWaitingList(User user) {
        waitingList.add(user);
    }
*/
    /**
     * Retrieves and removes the next user from the waiting list for the book.
     *
     * @return the next user in the waiting list, or `null` if the list is empty
     */
    /*public User getNextFromWaitingList() {
        return waitingList.poll(); 
    }

    /**
     * Checks whether there are users in the waiting list for the book.
     *
     * @return `true` if there are users in the waiting list; `false` otherwise
     */
/*    public boolean hasWaitingList() {
        return !waitingList.isEmpty();
    }
*/
    /**
     * Gets the description of the book.
     *
     * @return the book's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the book.
     *
     * @param description the new description of the book
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the author of the book.
     *
     * @return the book's author
     */
    public String getAuthor() {
        return author;
    }


    /**
     * Sets the author of the book.
     *
     * @param author the new author of the book
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the ISBN of the book.
     *
     * @return the book's ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the book.
     *
     * @param isbn the new ISBN of the book
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Checks if the book is available.
     *
     * @return `true` if the book is available; `false` otherwise
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets the availability of the book.
     *
     * @param available `true` to mark the book as available; `false` otherwise
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Gets the genre of the book.
     *
     * @return the book's genre
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Sets the genre of the book.
     *
     * @param genre the new genre of the book
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Gets the publication year of the book.
     *
     * @return the book's publication year
     */
    public int getPublicationYear() {
        return publicationYear;
    }

    /**
     * Sets the publication year of the book.
     *
     * @param publicationYear the new publication year of the book
     */

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    /**
     * Marks the book as borrowed.
     */
    public void borrow() {
        available = false; // Mark as borrowed
    }

    /**
     * Marks the book as reserved.
     */
    public void reserve() {
        available = false; // Mark as reserved
    }



    // Abstract methods to be implemented by subclasses
    public abstract boolean canBeReserved(User user);
    public abstract boolean canBeRenewed(User user);
}
