import java.time.LocalDateTime;

/**
 * Represents the rules governing the borrowing and reservation of physical books.
 * Implements the Rules interface to define specific behavior for borrowing, renewing, 
 * and reserving physical books.
 */
public class PhysicalBookRules implements Rules {

    private static final int STUDENT_BORROW_DAYS = 3;
    private static final int PROFESSOR_BORROW_DAYS = 7;
    private static final int MAX_RENEWAL_COUNT = 1
    		;
    private String description;
    private int maxDurationStudent;
    private int maxDurationProfessor;
    private boolean isRenewable;
    private boolean isBorrowable;
    private boolean isAvailableForAllUsers;
    private int reservationPeriodDays;  // Number of days a resource can be reserved
    private boolean borrowable_student;
    private boolean borrowable_professor;
    
    /**
     * Constructs a new PhysicalBookRules object with the specified properties.
     * 
     * @param description a description of the rules
     * @param maxDuration the maximum duration for borrowing the book
     * @param isRenewable indicates if the book can be renewed
     * @param isAvailableForAllUsers indicates if the book is available for all users
     * @param isBorrowable indicates if the book can be borrowed
     */
    public PhysicalBookRules(String description, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, int max_student, int max_professor, boolean p, boolean s) {
        this.description = description;
        this.maxDurationProfessor = max_professor;
        this.maxDurationStudent = max_student;
        this.isAvailableForAllUsers = isAvailableForAllUsers;
        this.isRenewable = isRenewable;
        this.isBorrowable = isBorrowable;
        this.isBorrowable = isBorrowable;
        this.borrowable_professor = p;
        this.borrowable_student = s;
    }

    /**
     * Prints the rules for borrowing physical books.
     * 
     * @param PBRules the PhysicalBookRules object containing the rules
     */
    public void printPhysicalBookRules(PhysicalBookRules PBRules, User user) {
        System.out.println("Physical Book Rules:");
        System.out.println("Description: " + PBRules.getDescription());
        System.out.println("Maximum Duration for a student: " + PBRules.getMaxDuration(user) + " days");
        System.out.println("Maximum Duration for a professor: " + PBRules.getMaxDuration(user) + " days");
        System.out.println("Renewable: " + (PBRules.isRenewable() ? "Yes" : "No"));
        System.out.println("Available for All Users: " + (PBRules.isAvailableForAllUsers() ? "Yes" : "No"));
        System.out.println("Borrowable: " + (PBRules.isBorrowable() ? "Yes" : "No"));
    }

    /**
     * Returns whether the physical book can be borrowed based on the borrowable flag 
     * and the user's type.
     * 
     * @return true if the book is borrowable, false otherwise
     */
	public boolean isBorrowable() {
		// TODO Auto-generated method stub
		return isBorrowable;
	}
	
    /**
     * Returns whether the physical book is available for all users to borrow.
     * 
     * @return true if the book is available for all users, false otherwise
     */
	public boolean isAvailableForAllUsers() {
		// TODO Auto-generated method stub
		return isAvailableForAllUsers;
	}
	
    /**
     * Returns whether the physical book can be renewed based on the rules.
     * 
     * @return true if the book can be renewed, false otherwise
     */
	public boolean isRenewable() {
		// TODO Auto-generated method stub
		return isRenewable;
	}
	
    /**
     * Returns the maximum duration for which the book can be borrowed.
     * 
     * @return the maximum borrowing duration in days
     */
	public int getMaxDuration(User user) {
		// TODO Auto-generated method stub
		if(user instanceof Student) {
			return maxDurationStudent;
		}
		return maxDurationProfessor;
	}
	
    /**
     * Returns a description of the borrowing rules for the physical book.
     * 
     * @return the description of the rules
     */
	public String getDescription() {
		// TODO Auto-generated method stub
		return description;
	}
	
    /**
     * Calculates the due date for a reserved book based on the reservation period.
     * 
     * @param user the user making the reservation
     * @param resource the library resource being reserved
     * @return the calculated reservation due date
     */
    @Override
    public LocalDateTime calculateReservationDueDate(User user, LibraryResource resource) {
        // Simply add the reservation period to the current time
        LocalDateTime currentTime = LocalDateTime.now();
        return currentTime.plusDays(reservationPeriodDays);
    }
 

    /**
     * Checks if a book can be borrowed by the specified user.
     * 
     * @param user the user attempting to borrow the book
     * @param resource the library resource being borrowed
     * @return true if the book can be borrowed, false otherwise
     */
    @Override
    public boolean canBeBorrowed(User user, LibraryResource resource) {
        // A book can be borrowed if it is available and the user is a Student or Professor
        if (resource instanceof Book && !resource.isAvailable()) {
            System.out.println("The book is already borrowed.");
            return false;
        }
        return user instanceof Student || user instanceof Professor;
    }


    /**
     * Returns the borrowing duration based on the user type.
     * 
     * @param user the user attempting to borrow the book
     * @return the number of days the book can be borrowed
     */
    @Override
    public int getBorrowDuration(User user) {
        // Duration depends on whether the user is a Student or Professor
        return (user instanceof Student) ? STUDENT_BORROW_DAYS : PROFESSOR_BORROW_DAYS;
    }

    /**
     * Checks if the book can be renewed based on the user's renewal count.
     * 
     * @param user the user attempting to renew the book
     * @param renewCount the current renewal count
     * @return true if the book can be renewed, false otherwise
     */
    
    @Override
    public boolean canBeRenewed(User user, int renewCount) {
        // Only professors can renew and only up to the max number of renewals
        return user instanceof Professor && renewCount <= MAX_RENEWAL_COUNT;
    }

    /**
     * Applies a penalty to the user for a late return of the book.
     * 
     * @param user the user returning the book late
     */
    @Override
    public void applyPenalty(User user) {
        // Apply penalty if the book is returned late
        if (user instanceof Student || user instanceof Professor) {
            user.setPenalty(7); // Example: 7-day penalty for late return
            System.out.println("Late penalty applied to user: " + user.getName());
        }
    }

    /**
     * Validates if the user is allowed to borrow the physical book.
     * 
     * @param user the user attempting to borrow the book
     * @param resource the library resource being borrowed
     * @return true if the user is allowed to borrow the book, false otherwise
     */
    @Override
    public boolean validateUser(User user, LibraryResource resource) {
        // A user must be either a Student or Professor to borrow a physical book
        return user instanceof Student || user instanceof Professor;
    }

    /**
     * Calculates the due date for returning the book based on the borrow duration.
     * 
     * @param user the user who borrowed the book
     * @return the calculated due date
     */
    @Override
    public LocalDateTime calculateDueDate(User user) {
        // Calculate due date based on borrow duration
        return LocalDateTime.now().plusDays(getBorrowDuration(user));
    }
    

    /**
     * Checks if the book can be reserved by the user.
     * 
     * @param user the user attempting to reserve the book
     * @param resource the library resource being reserved
     * @return true if the book can be reserved, false otherwise
     */
	@Override
	public boolean canReserve(User user, LibraryResource resource) {
		// TODO Auto-generated method stub
		return this.canBeBorrowed(user, resource);
	}
	
	
    /**
     * Returns a string representation of the physical book's borrowing rules.
     * 
     * @return a string representing the physical book's rules
     */
    public String toString() {
        return "Physical Book Rules - " +
                "description='" + description + '\'' +
                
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
