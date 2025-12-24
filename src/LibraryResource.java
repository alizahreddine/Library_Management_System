import java.time.LocalDateTime;

/**
 * The LibraryResource class represents a generic resource in the library, such as a book, journal, or digital resource.
 * It provides methods to manage the resource's availability, borrowing duration, returning, and associated rules.
 * Specific resource types should extend this class and implement abstract methods for resource-specific behavior.
 */
public abstract class LibraryResource {
    
    private String title; 
    private boolean isAvailable;  
    private Rules rules;
    private static final int MAX_DURATION = 1; 
    private LocalDateTime dueDate;  
    
    /**
     * Constructs a LibraryResource with the specified title, availability, rules, and due date.
     * 
     * @param title      the title of the resource
     * @param isAvailable the availability status of the resource
     * @param rules      the rules associated with borrowing the resource
     * @param dueDate    the due date for the resource
     */
    public LibraryResource(String title, boolean isAvailable, Rules rules, LocalDateTime dueDate) {
        this.title = title;
        this.isAvailable = isAvailable;
        this.rules = rules;
        this.dueDate = dueDate;
    }
    
 
    /**
     * Validates the duration for which a user can borrow a resource.
     * If the user has a penalty, they may not be allowed to borrow for the full maximum duration.
     * 
     * @param user the user requesting to borrow the resource
     * @param requestedDuration the requested duration (in days)
     * @return true if the requested duration is valid, false otherwise
     */
    public boolean validateDuration(User user, int requestedDuration) {
        // If the user has a penalty, they may not be allowed to borrow for the full maxDuration
        if (user.getPenalty() > 0) {
            System.out.println(user.getName() + " cannot borrow for the full duration due to penalty.");
            return false;
        }

        // Validate the requested duration against the max allowed duration
        if (requestedDuration > 0 && requestedDuration <= MAX_DURATION) {
            return true;  // User is allowed to borrow for the specified duration
        }

        System.out.println("Invalid borrowing duration for " + user.getName());
        return false;  // Invalid duration
    }

    /**
     * Marks the resource as returned and updates the user's return record.
     * 
     * @param user the user returning the resource
     */
    public void returnResource(User user) {
        // Mark the resource as returned
        setAvailable(true);
        user.returnResource(this);
        System.out.println(user.getName() + " returned the resource: " + getTitle());
    }

    // Getters and setters

    /**
     * Gets the title of the resource.
     * 
     * @return the title of the resource
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the resource.
     * 
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Checks if the resource is available.
     * 
     * @return true if the resource is available, false otherwise
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Sets the availability status of the resource.
     * 
     * @param available true to mark the resource as available, false otherwise
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Gets the due date for the resource.
     * 
     * @return the due date for the resource
     */
    public LocalDateTime getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date for the resource.
     * 
     * @param dueDate the due date to set
     */
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the rules associated with borrowing the resource.
     * 
     * @return the rules for borrowing the resource
     */
    public Rules getRules() {
        return rules;
    }

    /**
     * Sets the rules associated with borrowing the resource.
     * 
     * @param rules the rules to set
     */
    public void setRules(Rules rules) {
        this.rules = rules;
    }

    /**
     * Gets the maximum borrow duration for the resource.
     * 
     * @return the maximum borrow duration in days
     */
    public int getMaxDuration() {
        return MAX_DURATION;
    }

    /**
     * Determines whether the resource can be reserved by a user.
     * 
     * @param user the user attempting to reserve the resource
     * @return true if the resource can be reserved, false otherwise
     */
    public abstract boolean canBeReserved(User user);
    
    /**
     * Determines whether the resource can be renewed by a user.
     * 
     * @param user the user attempting to renew the resource
     * @return true if the resource can be renewed, false otherwise
     */
    public abstract boolean canBeRenewed(User user);


    /**
     * Determines whether the user can access the resource.
     * This method is a placeholder for future implementation (e.g., for digital resources).
     * 
     * @param user the user attempting to access the resource
     * @return false (currently, no access is implemented)
     */
    public boolean canAccess(User user) {
        return false;
    }
}
