import java.time.LocalDateTime;

/**
 * Represents the rules for a meeting room in the library system.
 * Implements the Rules interface and provides functionalities specific to the meeting room's borrowing, renewal,
 * and reservation policies, as well as its duration and availability conditions.
 */
public class MeetingRoomRules implements Rules {
	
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
     * Constructs a MeetingRoomRules object with specified rule details.
     * 
     * @param description the description of the meeting room's rules
     * @param maxDuration the maximum duration of the meeting room booking
     * @param isRenewable whether the meeting room is renewable
     * @param isAvailableForAllUsers whether the meeting room is available for all users
     * @param isBorrowable whether the meeting room can be borrowed
     */
	public MeetingRoomRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean p, boolean s)
	{
		this.description = description;
		this.maxDuration = maxDuration;
		this.isAvailableForAllUsers = isAvailableForAllUsers;
		this.isRenewable = isRenewable;
		this.isBorrowable = isBorrowable;
		borrowable_professor = p;
		borrowable_student = s;
		
	}
	
    /**
     * Calculates the due date for the reservation by adding the reservation period to the current time.
     * 
     * @param user the user making the reservation
     * @param resource the library resource being reserved
     * @return the calculated reservation due date
     */
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        // Simply add the reservation period to the current time
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }
    
    /**
     * Prints the meeting room's rules to the console.
     * 
     * @param MRRules the MeetingRoomRules object containing the rules to be printed
     */
    public void printMeetingRoomRules(MeetingRoomRules MRRules) {
        System.out.println("Meeting Room Rules:");
        System.out.println("Description: " + MRRules.getDescription());
        System.out.println("Maximum Duration: " + MRRules.getMaxDuration() + " hours");
        System.out.println("Renewable: " + (MRRules.isRenewable() ? "Yes" : "No"));
        System.out.println("Available for All Users: " + (MRRules.isAvailableForAllUsers() ? "Yes" : "No"));
        System.out.println("Borrowable: " + (MRRules.isBorrowable() ? "Yes" : "No"));
    }

    /**
     * Returns whether the resource is borrowable.
     * This method checks if the resource is eligible for borrowing.
     *
     * @return true if the resource is borrowable, false otherwise
     */
	public boolean isBorrowable() {
		// TODO Auto-generated method stub
		return isBorrowable;
	}
	
	/**
	 * Returns whether the resource is available for all users.
	 * This method checks if the resource is accessible to every user,
	 * without restrictions based on user type or other criteria.
	 *
	 * @return true if the resource is available for all users, false otherwise
	 */
	public boolean isAvailableForAllUsers() {
		// TODO Auto-generated method stub
		return isAvailableForAllUsers;
	}
	
	/**
	 * Returns whether the resource can be renewed.
	 * This method checks if the resource can be renewed for an extended period
	 * after its initial borrowing duration.
	 *
	 * @return true if the resource is renewable, false otherwise
	 */
	
	public boolean get_borrowable_student()
	{
		return borrowable_student;
	}
	
	public boolean get_borrowable_professor()
	{
		return borrowable_professor;
	}
	
	public boolean isRenewable() {
		// TODO Auto-generated method stub
		return isRenewable;
	}
	
	/**
	 * Returns the maximum duration for which the resource can be borrowed.
	 * This method provides the maximum number of days or hours the resource
	 * can be checked out by a user.
	 *
	 * @return the maximum duration (in hours or days) for borrowing the resource
	 */
	public int getMaxDuration() {
		// TODO Auto-generated method stub
		return maxDuration;
	}
	
	

/**
 * Returns the description of the resource.
 * This method provides a brief overview or summary of the resource,
 * explaining what it is or any special notes regarding its usage.
 *
 * @return a string representing the description of the resource
 */
	public String getDescription() {
		// TODO Auto-generated method stub
		return description;
	}

	

    /**
     * Checks if the meeting room can be borrowed by the user.
     * 
     * @param user the user attempting to borrow the meeting room
     * @param resource the library resource being borrowed
     * @return true if the user is eligible to borrow the meeting room (Student or Professor), false otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        return user instanceof Student || user instanceof Professor;
    }

    /**
     * Checks if the meeting room can be renewed by the user.
     * 
     * @param user the user attempting to renew the meeting room
     * @param renewCount the current renewal count
     * @return true if the meeting room is renewable and the renewal count does not exceed the maximum limit
     */
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        return isRenewable && renewCount<= MAX_RENEWAL_COUNT; // No renewals allowed
    }

   
    /**
     * Calculates the due date for borrowing the meeting room.
     * 
     * @param user the user who borrowed the meeting room
     * @return the calculated due date for the borrowed meeting room
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        return LocalDateTime.now().plusMinutes(getBorrowDuration(user));
    }

    

    /**
     * Checks if the user can reserve the meeting room.
     * 
     * @param user the user attempting to reserve the meeting room
     * @param resource the library resource being reserved
     * @return false as meeting rooms cannot be reserved according to the current rules
     */

	@Override
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return false;
	}

    /**
     * Returns the borrow duration for the meeting room. 
     * Since meeting rooms are not borrowed in the traditional sense, this method returns 0.
     * 
     * @param user the user requesting the borrow duration
     * @return 0 as meeting rooms are not borrowed
     */
	@Override
	public int getBorrowDuration(User user) {
		// TODO Auto-generated method stub
		return 0;
	}

    /**
     * Validates whether the user is allowed to borrow the meeting room based on the resource's rules.
     * 
     * @param user the user requesting to borrow the meeting room
     * @param resource the library resource being borrowed
     * @return false, as no specific validation is implemented for this case
     */
	@Override
	public boolean validateUser(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return true;
	}




    /**
     * Applies a penalty to the user. Currently, no penalty mechanism is implemented.
     * 
     * @param user the user to whom the penalty will be applied
     */
	@Override
	public void applyPenalty(User user) {
		//no penlty
		
	}
	
	   /**
     * Returns a string representation of the meeting room rules.
     * 
     * @return a string containing the description, max duration, renewability, availability, and borrowability status
     */
    public String toString() {
        return "Meeting Room Rules - " +
                "description='" + description + '\'' +
                ", maxDuration=" + maxDuration +
                ", isRenewable=" + isRenewable +
                ", isAvailableForAllUsers=" + isAvailableForAllUsers +
                ", isBorrowable=" + isBorrowable +
                '}';
}
    
}