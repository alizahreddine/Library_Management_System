import java.time.LocalDateTime;

/**
 * Represents the rules and policies associated with borrowing a PC in the library system.
 * Implements the `Rules` interface to provide behaviors like borrowing, renewing, and validating users.
 */
public class PCRules implements Rules {

	private static final int MAX_RENEWAL_COUNT = 2;
    private String description;
    private int maxDuration;
    private boolean isRenewable;
    private boolean isBorrowable;
    private boolean isAvailableForAllUsers;
    private int reservationPeriodDays;
    private boolean renewable_students;
    private boolean renewable_professors;
    
    private boolean borrowable_students;
    private boolean borrowable_professors;
    
    
  
    /**
     * Constructs the PCRules object with the specified properties.
     * 
     * @param description the description of the PC borrowing rules
     * @param maxDuration the maximum duration for borrowing the PC
     * @param isRenewable whether the PC can be renewed
     * @param isAvailableForAllUsers whether the PC is available for all users
     * @param isBorrowable whether the PC can be borrowed
     */
    public PCRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean s, boolean p, boolean p2, boolean s2) {
        this.description = description;
        this.maxDuration = maxDuration;
        this.isAvailableForAllUsers = isAvailableForAllUsers;
        this.isRenewable = isRenewable;
        this.isBorrowable = isBorrowable;
        this.renewable_professors = p;
        this.renewable_students = s;
        this.borrowable_professors=p2;
        this.borrowable_students = s2;
    }
    
    /**
     * Calculates the reservation due date for the PC based on the reservation period.
     * 
     * @param user the user requesting the reservation
     * @param resource the resource (PC) being reserved
     * @return the calculated reservation due date
     */
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }
    
    /**
     * Prints the details of the PCRules.
     * @param PCRules whose details will be printed
     */
    public void printPCRules(PCRules PCRules) {
        System.out.println("PC Rules:");
        System.out.println("Description: " + PCRules.getDescription());
        System.out.println("Maximum Duration: " + PCRules.getMaxDuration() + " hours");
        System.out.println("Renewable for students? " + (PCRules.renewable_students ));
        System.out.println("Renewable for professors? " + (PCRules.renewable_professors ));
        System.out.println("Available for All Users: " + (PCRules.isAvailableForAllUsers() ? "Yes" : "No"));
        System.out.println("Borrowable: " + (PCRules.isBorrowable() ? "Yes" : "No"));
    }

    /**
     * Checks whether the PC can be borrowed.
     * 
     * @return true if the PC can be borrowed, false otherwise
     */
	public boolean isBorrowable() {
		// TODO Auto-generated method stub
		return isBorrowable;
	}
	
    /**
     * Checks whether the PC can be borrowed.
     * 
     * @return true if the PC can be borrowed, false otherwise
     */
	public boolean isAvailableForAllUsers() {
		// TODO Auto-generated method stub
		return isAvailableForAllUsers;
	}
	
    /**
     * Checks whether the PC is renewable.
     * 
     * @return true if the PC is renewable, false otherwise
     */
	public boolean isRenewable(User user) {
		// TODO Auto-generated method stub
		if(user instanceof Student)
		{
			return renewable_students;
		}
		return renewable_professors;
	}
	
    /**
     * Gets the maximum borrow duration for the PC.
     * 
     * @return the maximum borrow duration in minutes
     */
	public int getMaxDuration() {
		// TODO Auto-generated method stub
		return maxDuration;
	}
	
    /**
     * Gets the description of the PC rules.
     * 
     * @return the description of the PC rules
     */
	public String getDescription() {
		// TODO Auto-generated method stub
		return description;
	}
	
    /**
     * Determines if a user can reserve the PC (always false for this class).
     * 
     * @param user the user attempting to reserve the PC
     * @param resource the PC being reserved
     * @return false, as PCs cannot be reserved
     */
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return this.canBeBorrowed(user, resource);
	}

	
    /**
     * Checks whether the PC can be borrowed by a user.
     * 
     * @param user the user attempting to borrow the PC
     * @param resource the PC being borrowed
     * @return true if the PC can be borrowed, false otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        // PCs can be borrowed if `isBorrowable` is true
        return isBorrowable;
    }

    /**
     * Gets the maximum borrow duration for the PC.
     * 
     * @param user the user borrowing the PC
     * @return the maximum borrow duration in minutes
     */
    @Override
    public int getBorrowDuration(User user) {
        // Return the max duration PCs can be borrowed
        return maxDuration;
    }

    /**
     * Checks if the PC can be renewed by the user.
     * 
     * @param user the user attempting to renew the PC
     * @param renewCount the current renewal count
     * @return true if the PC can be renewed, false otherwise
     */
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        // PCs can be renewed based on the `isRenewable` flag
        return isRenewable && renewCount <= MAX_RENEWAL_COUNT;
    }

    /**
     * Applies a penalty for late return of the PC.
     * 
     * @param user the user who returned the PC late
     */
    @Override
    public void applyPenalty(User user) {
        // Apply penalty for late return of the PC
        System.out.println("Penalty applied for late return of PC.");
    }

    /**
     * Validates whether a user can borrow the PC based on their type (Student or Professor).
     * 
     * @param user the user attempting to borrow the PC
     * @param resource the PC being borrowed
     * @return true if the user can borrow the PC, false otherwise
     */
    @Override
    public boolean validateUser(User user, LibraryResource resource) {
        // Only students or professors can access the PC
        if (user instanceof Student || user instanceof Professor) {
            return true;
        }
        System.out.println("User " + user.getName() + " cannot access the PC.");
        return false;
    }

    
    /**
     * Calculates the due date for the PC based on the borrow duration.
     * 
     * @param user the user borrowing the PC
     * @return the calculated due date
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        // Calculate due date based on the borrow duration (if needed)
        LocalDateTime borrowTime = LocalDateTime.now();
        return borrowTime.plusMinutes(getBorrowDuration(user));
    }
    
    /**
     * Returns a string representation of the PCRules object.
     * 
     * @return a string representation of the PCRules object
     */
    public String toString() {
        return "PC Rules - " +
                "description='" + description + '\'' +
                ", maxDuration=" + maxDuration +
                ", isRenewable=" + isRenewable +
                ", isAvailableForAllUsers=" + isAvailableForAllUsers +
                ", isBorrowable=" + isBorrowable +
                '}';
    }
    
	public boolean get_borrowable_student()
	{
		return borrowable_students;
	}
	
	public boolean get_borrowable_professor()
	{
		return borrowable_professors;
	}
}

