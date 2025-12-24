import java.time.LocalDateTime;

/**
 * Represents the rules associated with borrowing and accessing eBooks in the library system.
 * This includes settings for duration, renewability, availability, and borrowing permissions.
 */ 
public class eBookRules implements Rules {

	private static final int MAX_RENEWAL_COUNT = 2;
    private String description;
    private int maxDuration;
    private boolean isRenewable;
    private boolean isBorrowable;
    private boolean isAvailableForAllUsers;
    private int reservationPeriodDays;
    private boolean borrowable_student;
    private boolean borrowable_professor;
    
    /**
     * Calculates the reservation due date for an eBook based on the current time and reservation period.
     *
     * @param user      the user reserving the eBook
     * @param resource  the eBook being reserved
     * @return the due date for the reservation
     */
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }
    
    /**
     * Constructs a new eBookRules instance with specified parameters.
     *
     * @param description              a brief description of the rules
     * @param maxDuration              the maximum borrowing duration for an eBook
     * @param isRenewable              whether the eBook can be renewed
     * @param isAvailableForAllUsers   whether the eBook is accessible to all users
     * @param isBorrowable             whether the eBook can be borrowed
     */
   public eBookRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable ,boolean p, boolean s) {
        this.description = description;
        this.maxDuration = maxDuration;
        this.isAvailableForAllUsers = isAvailableForAllUsers;
        this.isRenewable = isRenewable;
        this.isBorrowable = isBorrowable;
        this.borrowable_professor = p;
        this.borrowable_student = s;
    }

    
   /**
    * Prints the details of the eBook rules.
    *
    * @param eBookRules the rules to be printed
    */
    public void printeBookRules(eBookRules eBookRules) {
        System.out.println("eBook Rules:");
        System.out.println("Description: " + eBookRules.getDescription());
        System.out.println("Maximum Duration: " + eBookRules.getMaxDuration() + " hours");
        System.out.println("Renewable: " + (eBookRules.isRenewable() ? "Yes" : "No"));
        System.out.println("Available for All Users: " + (eBookRules.isAvailableForAllUsers() ? "Yes" : "No"));
        System.out.println("Borrowable: " + (eBookRules.isBorrowable() ? "Yes" : "No"));
    }

    /**
     * Checks if the eBook can be borrowed.
     *
     * @return {@code true} if the eBook can be borrowed, {@code false} otherwise
     */
	public boolean isBorrowable() {
		// TODO Auto-generated method stub
		return isBorrowable;
	}
	
    /**
     * Checks if the eBook is available for all users.
     *
     * @return {@code true} if available for all users, {@code false} otherwise
     */
	public boolean isAvailableForAllUsers() {
		// TODO Auto-generated method stub
		return isAvailableForAllUsers;
	}
	
    /**
     * Checks if the eBook can be renewed.
     *
     * @return {@code true} if renewable, {@code false} otherwise
     */
	public boolean isRenewable() {
		// TODO Auto-generated method stub
		return isRenewable;
	}
	
    /**
     * Retrieves the maximum borrowing duration.
     *
     * @return the maximum duration in hours
     */
	public int getMaxDuration() {
		// TODO Auto-generated method stub
		return maxDuration;
	}
	
    /**
     * Retrieves the description of the rules.
     *
     * @return the description
     */
	public String getDescription() {
		// TODO Auto-generated method stub
		return description;
	}
	
    /**
     * Checks if a user can borrow an eBook based on the rules.
     *
     * @param user      the user attempting to borrow
     * @param resource  the eBook being borrowed
     * @return {@code true} if the user can borrow, {@code false} otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        return isBorrowable; // eBooks are always borrowable if `isBorrowable` is true
    }

    /**
     * Retrieves the borrowing duration for a user.
     *
     * @param user the user borrowing the eBook
     * @return the borrowing duration in hours
     */
    @Override
    public int getBorrowDuration(User user) {
        return maxDuration; // Return max duration for eBooks
    }

    /**
     * Checks if an eBook can be renewed for a user.
     *
     * @param user       the user attempting to renew
     * @param renewCount the number of times the eBook has already been renewed
     * @return {@code true} if renewable, {@code false} otherwise
     */
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        // eBooks cannot be renewed
        return isRenewable && renewCount <= MAX_RENEWAL_COUNT; // Return the renewable flag (eBooks cannot be renewed)
    }

    /**
     * Applies a penalty for late return of the eBook.
     *
     * @param user the user who returned the eBook late
     */
    @Override
    public void applyPenalty(User user) {
        // eBooks do not have late penalties
        System.out.println("No late penalties for eBooks.");
    }

    
    /**
     * Validates if a user can access the eBook.
     *
     * @param user      the user attempting to access
     * @param resource  the eBook being accessed
     * @return {@code true} if the user can access, {@code false} otherwise
     */
    @Override
    public boolean validateUser(User user, LibraryResource resource) {
        // Example: eBooks can be accessed by all users if `isAvailableForAllUsers` is true
        if (isAvailableForAllUsers) {
            return true;
        }
        System.out.println("User " + user.getName() + " cannot access this eBook.");
        return false;
    }

    /**
     * Calculates the due date for borrowing an eBook.
     *
     * @param user the user borrowing the eBook
     * @return the calculated due date
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        // eBooks have no due date or can have a fixed due date
        LocalDateTime borrowTime = LocalDateTime.now();
        return borrowTime.plusMinutes(getBorrowDuration(user)); // Add the max borrow duration
    }
    
    /**
     * Checks if an eBook can be reserved.
     *
     * @param user      the user attempting to reserve
     * @param resource  the eBook being reserved
     * @return {@code true} if reservable, {@code false} otherwise
     */
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return this.canBeBorrowed(user, resource);
	}
	
    /**
     * Returns a string representation of the eBook rules.
     *
     * @return a string representation of the eBook rules
     */
	 public String toString() {
	        return "eBookRules - " +
	                "description='" + description + '\'' +
	                ", maxDuration=" + maxDuration +
	                ", isRenewable=" + isRenewable +
	                ", isAvailableForAllUsers=" + isAvailableForAllUsers +
	                ", isBorrowable=" + isBorrowable +
	                '}';
	    }
	

public boolean get_borrowable_student()
{
	return borrowable_student;
}

public boolean get_borrowable_professor()
{
	return borrowable_professor;
}
}
