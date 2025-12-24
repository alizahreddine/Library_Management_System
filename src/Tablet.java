import java.time.LocalDateTime;


/**
 * The Tablet class represents an electronic resource (tablet) in the library system.
 * It extends the ElectronicResource class and adds shelf-specific information.
 */

public class Tablet extends ElectronicResource {
    private String shelf;

    /**
     * Constructs a Tablet object with the specified brand, shelf location, title, availability, rules, and due date.
     *
     * @param brand the brand of the tablet
     * @param shelf the shelf location of the tablet
     * @param title the title of the tablet
     * @param isAvailable the availability status of the tablet
     * @param rules the rules associated with the tablet
     * @param dueDate the due date when the tablet is due
     */
    
    public Tablet(String brand, String shelf, String title, boolean isAvailable, TabletRules rules, LocalDateTime dueDate) {
        super(brand, title, isAvailable, rules, dueDate); // Calls the parent constructor with all required arguments
        this.shelf = shelf;
    }

    /**
     * Returns the shelf location of the tablet.
     *
     * @return the shelf location of the tablet
     */
    public String getShelf() {
        return shelf;
    }

    /**
     * Sets the shelf location of the tablet.
     *
     * @param shelf the new shelf location of the tablet
     */
    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    
    /**
     * Returns a string representation of the Tablet object, including the tablet's brand, title, availability, and shelf location.
     *
     * @return a string representation of the tablet
     */
    @Override
    public String toString() {
        return "Tablet - " + super.toString() + ", Shelf: " + shelf;
    }

    

    /**
     * Determines whether the tablet can be reserved by a user.
     * Tablets cannot be reserved based on the current implementation.
     *
     * @param user the user attempting to reserve the tablet
     * @return false, indicating that tablets cannot be reserved
     */
    @Override
    public boolean canBeReserved(User user) {
        // Tablets cannot be reserved (based on the assumption that tablets are not reserved)
        return false;
    }

    /**
     * Determines whether the tablet can be renewed by a user.
     * Tablets can be renewed based on the current implementation.
     *
     * @param user the user attempting to renew the tablet
     * @return true, indicating that tablets can be renewed
     */
    @Override
    public boolean canBeRenewed(User user) {
        // Tablets can be renewed (based on the assumption that tablets can be renewed)
        return true;
    }
}
