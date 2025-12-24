import java.time.LocalDateTime;

/**
 * This class implements the {@link Rules} interface to define specific borrowing,
 * renewal, and reservation rules for electronic resources in a library system.
 * It contains methods to check eligibility for borrowing, calculate due dates, 
 * apply penalties, and more, with specific logic for electronic resources.
 */

public class ElectronicResourcesRules implements Rules {

	private static final int MAX_RENEWAL_COUNT = 2;
    private int reservationPeriodDays;
    private boolean borrowable_student;
    private boolean borrowable_professor;
    
    /**
     * Constructs an instance of the ElectronicResourcesRules class with a specified 
     * reservation period in days. This constructor initializes the reservation period 
     * and sets up the rules for borrowing, renewing, and reserving electronic resources.
     *
     * @param reservationPeriodDays the number of days for the reservation period
     */
    public ElectronicResourcesRules(int reservationPeriodDays, boolean p, boolean s) {
        this.reservationPeriodDays = reservationPeriodDays;
       
        this.borrowable_professor = p;
        this.borrowable_student = s;
    }
    
    /**
     * Calculates the due date for a reservation based on the current time and the
     * specified reservation period in days.
     *
     * @param user the user making the reservation
     * @param resource the library resource being reserved
     * @return the LocalDateTime representing the due date of the reservation
     */
    
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }
    
    
    /**
     * Determines whether a user can borrow an electronic resource.
     * In this implementation, only students can borrow electronic resources.
     *
     * @param user the user trying to borrow the resource
     * @param resource the library resource being requested
     * @return true if the user can borrow the resource, false otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        // Example: Only students can borrow electronic resources
        if (user instanceof Student) {
            return true;
        }
        System.out.println("User " + user.getName() + " cannot borrow this electronic resource.");
        return false;
    }


    /**
     * Returns the duration for which an electronic resource can be borrowed.
     * In this implementation, electronic resources can only be borrowed for 1 hour.
     *
     * @param user the user borrowing the resource
     * @return the duration in minutes (60 minutes for electronic resources)
     */
    @Override
    public int getBorrowDuration(User user) {
        // Example: Electronic resources can only be borrowed for 1 hour (60 minutes)
        return 60;
    }

    
    /**
     * Determines whether an electronic resource can be renewed.
     * Electronic resources cannot be renewed.
     *
     * @param user the user requesting the renewal
     * @param renewCount the current renewal count
     * @return false because electronic resources cannot be renewed
     */
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        // Electronic resources cannot be renewed
        return false && renewCount <= MAX_RENEWAL_COUNT;
    }

    
    /**
     * Applies a penalty to the user for the late return of an electronic resource.
     * This method simply prints a message, but could be expanded with actual penalty logic.
     *
     * @param user the user who returned the resource late
     */
    @Override
    public void applyPenalty(User user) {
        // Example: Penalty applied for late return of electronic resource
        System.out.println("Penalty applied for late return of electronic resource.");
    }

    
    /**
     * Validates whether a user is eligible to borrow an electronic resource.
     * Only students are allowed to borrow electronic resources.
     *
     * @param user the user trying to borrow the resource
     * @param resource the library resource being borrowed
     * @return true if the user is a student and eligible to borrow the resource, false otherwise
     */
    @Override
    public boolean validateUser(User user, LibraryResource resource) {
        // Only students can access electronic resources
        return user instanceof Student;
    }

    
    /**
     * Calculates the due date for borrowing an electronic resource based on the borrow duration.
     *
     * @param user the user borrowing the resource
     * @return the LocalDateTime representing the due date of the resource
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        // For electronic resources, the due date is calculated based on the borrow duration
        LocalDateTime borrowTime = LocalDateTime.now();
        return borrowTime.plusMinutes(getBorrowDuration(user));
    }
    
    /**
     * Determines whether a user can reserve an electronic resource.
     * In this implementation, the rule for reserving is the same as borrowing.
     *
     * @param user the user attempting to reserve the resource
     * @param resource the library resource to be reserved
     * @return true if the user can reserve the resource, false otherwise
     */
    
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return this.canBeBorrowed(user, resource);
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
