import java.time.LocalDateTime;
/**
 * The TabletRules class defines the borrowing and reservation rules for tablets in the library system.
 * It implements the Rules interface and manages properties like borrow duration, renewability, and user accessibility.
 */
public class TabletRules implements Rules {

    private String description;
    private int maxDuration;
    private boolean isRenewable;
    private boolean isBorrowable;
    private boolean isAvailableForAllUsers;
    private boolean renewable_students;
    private boolean renewable_professors;
    private boolean borrowable_student;
    private boolean borrowable_professor;

    private int reservationPeriodDays;
    
    /**
     * Constructs a TabletRules object with the specified properties.
     *
     * @param description the description of the tablet's borrowing rules
     * @param maxDuration the maximum duration (in hours) a tablet can be borrowed
     * @param isRenewable whether the tablet can be renewed
     * @param isAvailableForAllUsers whether the tablet is available for all users
     * @param isBorrowable whether the tablet can be borrowed
     */
    
    public TabletRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean s, boolean p, boolean p1, boolean s1) {
        this.description = description;
        this.maxDuration = maxDuration;
        this.isAvailableForAllUsers = isAvailableForAllUsers;
        this.isRenewable = isRenewable;
        this.isBorrowable = isBorrowable;
        this.renewable_professors = p;
        this.renewable_students = s;
        this.borrowable_professor = p1;
        this.borrowable_student = s1;
    }
    
    
    /**
     * Calculates the due date for a reservation based on the current time and the reservation period.
     *
     * @param user the user making the reservation
     * @param resource the library resource being reserved
     * @return the calculated due date for the reservation
     */
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        // Simply add the reservation period to the current time
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }

    /**
     * Prints the tablet's borrowing rules.
     *
     * @param tabletRules the TabletRules object containing the rules to print
     */	
    public void printTabletRules(TabletRules tabletRules) {
        System.out.println("Tablet Rules:");
        System.out.println("Description: " + tabletRules.getDescription());
        System.out.println("Maximum Duration: " + tabletRules.getMaxDuration() + " hours");
        System.out.println("Renewable students? " + (tabletRules.renewable_students));
        System.out.println("Renewable professors? " + (tabletRules.renewable_professors));
        System.out.println("Available for All Users: " + (tabletRules.isAvailableForAllUsers() ? "Yes" : "No"));
        System.out.println("Borrowable: " + (tabletRules.isBorrowable() ? "Yes" : "No"));
    }

    /**
     * Returns whether the tablet can be borrowed.
     *
     * @return true if the tablet can be borrowed, false otherwise
     */
	public boolean isBorrowable() {
		// TODO Auto-generated method stub
		return isBorrowable;
	}
	
	   /**
     * Returns whether the tablet is available for all users.
     *
     * @return true if the tablet is available for all users, false otherwise
     */
	public boolean isAvailableForAllUsers() {
		// TODO Auto-generated method stub
		return isAvailableForAllUsers;
	}
	
    /**
     * Returns whether the tablet can be renewed.
     *
     * @return true if the tablet can be renewed, false otherwise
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
     * Returns the maximum duration (in hours) that the tablet can be borrowed.
     *
     * @return the maximum borrow duration in hours
     */
	public int getMaxDuration() {
		// TODO Auto-generated method stub
		return maxDuration;
	}
	
	
    /**
     * Returns the description of the tablet's borrowing rules.
     *
     * @return the description of the tablet's rules
     */
	public String getDescription() {
		// TODO Auto-generated method stub
		return description;
	}
	
    /**
     * Determines whether a user can reserve a tablet based on the borrowable status.
     *
     * @param user the user attempting to reserve the tablet
     * @param resource the resource being reserved
     * @return true if the user can reserve the tablet, false otherwise
     */
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return this.canBeBorrowed(user, resource);
	}

    /**
     * Determines whether the tablet can be borrowed by a user.
     *
     * @param user the user attempting to borrow the tablet
     * @param resource the resource being borrowed
     * @return true if the tablet can be borrowed, false otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        // Tablets can be borrowed if `isBorrowable` is true
        return isBorrowable;
    }

    
    /**
     * Returns the duration for which the tablet can be borrowed (in minutes).
     *
     * @param user the user borrowing the tablet
     * @return the borrow duration in minutes
     */
    
    @Override
    public int getBorrowDuration(User user) {
        // Return the max duration tablets can be borrowed
        return maxDuration;
    }

    
    /**
     * Determines whether the tablet can be renewed based on the renewal status.
     *
     * @param user the user attempting to renew the tablet
     * @param renewCount the current renewal count
     * @return true if the tablet can be renewed, false otherwise
     */
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        // Tablets can be renewed based on the `isRenewable` flag
        return isRenewable;
    }

    
    /**
     * Applies a penalty for the late return of the tablet.
     *
     * @param user the user who is returning the tablet
     */
    @Override
    public void applyPenalty(User user) {
        // Apply penalty for late return of the tablet
        System.out.println("Penalty applied for late return of tablet.");
    }

    /**
     * Validates whether a user is allowed to access the tablet.
     * Only students and professors can access the tablet.
     *
     * @param user the user requesting access to the tablet
     * @param resource the tablet resource being accessed
     * @return true if the user can access the tablet, false otherwise
     */
    @Override
    public boolean validateUser(User user, LibraryResource resource) {
        // Only students or professors can access the tablet
        if (user instanceof Student || user instanceof Professor) {
            return true;
        }
        System.out.println("User " + user.getName() + " cannot access the tablet.");
        return false;
    }

    
    /**
     * Calculates the due date for the tablet based on the borrowing duration.
     *
     * @param user the user borrowing the tablet
     * @return the due date for the tablet
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        // Calculate due date based on the borrow duration (if needed)
        LocalDateTime borrowTime = LocalDateTime.now();
        return borrowTime.plusMinutes(getBorrowDuration(user));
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
