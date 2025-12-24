import java.time.LocalDateTime;

/**
 * The Rules interface defines the common contract for resource borrowing and reservation rules.
 * It specifies the methods to handle borrowing, renewing, penalties, user validation, and reservation management.
 */

public interface Rules {
	 /**
     * Determines if a user can borrow a specific resource based on the resource's rules.
     * 
     * @param user the user attempting to borrow the resource
     * @param resource the library resource being borrowed
     * @return true if the user can borrow the resource, false otherwise
     */
	   public boolean canBeBorrowed(User user, LibraryResource resource);
	    
	    /**
	     * Returns the duration for which a user can borrow a resource.
	     * 
	     * @param user the user borrowing the resource
	     * @return the borrow duration (in days or hours)
	     */
	   public int getBorrowDuration(User user);
	    /**
	     * Checks if a resource can be renewed based on the user's borrow count.
	     * 
	     * @param user the user requesting the renewal
	     * @param renewCount the number of times the resource has been renewed
	     * @return true if the resource can be renewed, false otherwise
	     */
	   public boolean canBeRenewed(User user, int renewCount);
	    /**
	     * Applies a penalty to the user if the resource is returned late.
	     * 
	     * @param user the user who is late returning the resource
	     */
	    public void applyPenalty(User user);
	    
	    /**
	     * Validates whether the user is allowed to access the resource.
	     * 
	     * @param user the user requesting access
	     * @param resource the library resource being accessed
	     * @return true if the user is authorized to access the resource, false otherwise
	     */
	   public  boolean validateUser(User user, LibraryResource resource);
	    
	    /**
	     * Calculates the due date for a borrowed resource.
	     * 
	     * @param user the user who borrowed the resource
	     * @return the calculated due date for the resource
	     */
	    public LocalDateTime calculateDueDate(User user);
	    
	    /**
	     * Determines if the user can reserve the resource.
	     * 
	     * @param user the user requesting the reservation
	     * @param resource the library resource being reserved
	     * @return true if the user can reserve the resource, false otherwise
	     */
	    
	    public boolean canReserve(User user, LibraryResource resource);
	    
	    /**
	     * Calculates the due date for a reservation.
	     * 
	     * @param user the user who reserved the resource
	     * @param resource the library resource being reserved
	     * @return the calculated reservation due date
	     */
	    
	    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource);
	    
		public boolean get_borrowable_student();
	
		
		public boolean get_borrowable_professor();
	
}
