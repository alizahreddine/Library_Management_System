import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
//import java.util.Queue;


/**
 * Represents a user of the library system (e.g., student, professor) with attributes such as name, contact details,
 * borrowed resources, reserved resources, penalties, and login status. The User class manages the borrowing, returning, 
 * and reserving of resources, as well as penalties and user-specific actions.
 */

public abstract class User {
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private Faculty faculty;
    private String id;
    private int penalty;
    private String password;
    private List<Book> borrowedBooks;
    private List<Book> reservedBooks;
    private List<LibraryResource> returnHistory;
    private University university;
    private List<LibraryResource> borrowedResources;
    private List<LibraryResource> reservedResources;
    private boolean loggedIn;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private List<String> penalties = new ArrayList<>();
    private List<ReservationRecord> reservationRecords;
 


    
    /**
     * Constructs a User object with the specified details.
     *
     * @param name the name of the user
     * @param address the address of the user
     * @param phoneNumber the phone number of the user
     * @param email the email of the user
     * @param faculty the faculty associated with the user
     * @param id the unique identifier for the user
     * @param pen the initial penalty points for the user
     * @param password the password for user login
     * @param university the university the user is associated with
     */
    
    public User(String name, String address, String phoneNumber, String email, Faculty faculty, String id, String password ,University university) {
        this.name = name;
        this.setAddress(address);
        this.setPhoneNumber(phoneNumber);
        this.email = email;
        this.faculty = faculty;
        this.id = id;
        this.borrowedBooks = new ArrayList<>();
        this.setReservedBooks(new ArrayList<>());
        this.returnHistory = new ArrayList<>();
        this.university = university;
        penalty = 0;
        this.password= password;
        this.borrowedResources = new ArrayList<>();
        this.reservedResources = new ArrayList<>();
        this.loggedIn = false;
        this.reservationRecords = new ArrayList<>();
        
    }

    /**
     * Logs the user in by verifying email and password.
     *
     * @param email the email of the user
     * @param password the password of the user
     * @return true if login is successful, false otherwise
     */
    public boolean login(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) {
            loggedIn = true;  // User is authenticated and logged in
            System.out.println(email + " logged in successfully.");
            return true;  // Return true if login is successful
        } else {
            System.out.println("Invalid email or password.");
            return false;  // Return false if credentials do not match
        }
    }
    
    /**
     * Borrows a book (or resource) if the user can borrow it.
     *
     * @param book the book to borrow
     */
    
    public void borrowBook(Book book) {

    	
       
            borrowedBooks.add(book);
            borrowedResources.add(book);
            BorrowRecord record = new BorrowRecord(book, LocalDateTime.now(), book.getRules().calculateDueDate(this));
            borrowRecords.add(record);
           
        
    }
    
    /**
     * Reserves a book (or resource) if the user can reserve it.
     *
     * @param resource the library resource to reserve
     * @return true if the resource is reserved successfully, false otherwise
     */
    
    // Reserve a book (or resource)
    public boolean reserveBook(LibraryResource resource) {
        if (canReserve()) {
            if (!reservedResources.contains(resource)) {
                reservedResources.add(resource);
                BorrowRecord record = new BorrowRecord(resource, LocalDateTime.now(), resource.getRules().calculateDueDate(this));
                borrowRecords.add(record);
                reserveResource(resource);
                
               
                return true;
            } else {
               
                return false;
            }
        } else {
         
            return false;
        }
    }
    
    
    /**
     * Returns a borrowed resource (book or other library resource).
     * If the resource is returned late, penalty points are applied.
     *
     * @param resource the library resource to return
     * @param isLate indicates whether the return is late
     */
    // Return a book (or resource)
    public void returnBook(LibraryResource resource, boolean isLate) {
        if (borrowedResources.contains(resource) || borrowedBooks.contains(resource)) {
            borrowedResources.remove(resource);
            borrowedBooks.remove(resource);
            BorrowRecord record = getBorrowRecordForResource(resource);

            if (record != null) {
                LocalDateTime dueDate = record.getDueDate();
                LocalDateTime returnDate = LocalDateTime.now();

                if (returnDate.isAfter(dueDate) || isLate) {
                    // Calculate days late
                    long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);

                    // Retrieve max duration from resource's rules
                    int maxDuration = resource.getMaxDuration();

                    // Determine penalty points (e.g., 10 points per day late, scaled by max duration)
                    int penaltyPoints = (int) daysLate * 10 / maxDuration;

                    // Apply penalty to the user
                    //addPenaltyPoints(penaltyPoints);

                    System.out.println(name + " returned the resource late: " + resource.getTitle());
                    //System.out.println("Penalty points added: " + penaltyPoints);
                } else {
                    System.out.println(name + " returned the resource on time: " + resource.getTitle());
                }

                borrowRecords.remove(record);
            } else {
                System.out.println("No borrow record found for the resource: " + resource.getTitle());
            }
        } else {
            System.out.println("Resource not found in borrowed list: " + resource.getTitle());
        }
     
            if (isLate) {
            	setPenalty(getPenalty()+10);
            }
         
        }
    

    
    


    /**
     * Borrows a resource (LibraryResource) for the user, provided the user is not under penalty and the resource is available.
     * The resource is added to the user's borrowed list, and a borrow record is created with the resource's due date.
     * 
     * @param resource the resource to borrow
     */
    // Borrow a Resource (LibraryResource)
    public void borrowResource(LibraryResource resource) {
        int penaltyThreshold = 50; // Define a penalty threshold (example value)
        
        // Check if the user is under penalty
        if (penalty >= penaltyThreshold) {
            System.out.println("Borrowing denied for " + name + ". Penalty points: " + penalty);
            return; // Exit the method if penalty exceeds the threshold
        }

        // Proceed to borrow the resource
        if (resource != null && canBorrowResource(resource)) {
            borrowedResources.add(resource);
            if(resource instanceof Book) {
            	borrowedBooks.add((Book)resource);
            }
            resource.setAvailable(false); // Mark as borrowed
            BorrowRecord record = new BorrowRecord(resource, LocalDateTime.now(), resource.getRules().calculateDueDate(this));
            borrowRecords.add(record);
          //  LocalDateTime p = LocalDateTime.now();
           // LocalDateTime q = LocalDateTime.now();
            //reservationRecords.add(resource,p,q);
            //System.out.println(name + " borrowed the resource: " + resource.getTitle());
        } else {
            System.out.println("Borrowing failed for " + name + ". Resource unavailable or not allowed.");
        }
    }


    /**
     * Returns a borrowed resource (LibraryResource). If the resource is returned late, a penalty is applied to the user.
     * The borrow record for the resource is updated, and the resource is marked as available again.
     * 
     * @param resource the resource to return
     */
    // Return a borrowed Resource (LibraryResource)
    public void returnResource(LibraryResource resource) {
        if (borrowedResources.contains(resource)) {
            borrowedResources.remove(resource);
            returnHistory.add(resource);
            resource.setAvailable(true); // Mark as available
            BorrowRecord record = getBorrowRecordForResource(resource);

            if (record != null) {
                LocalDateTime dueDate = record.getDueDate();
                LocalDateTime returnDate = LocalDateTime.now();

                if (returnDate.isAfter(dueDate)) {
                    // Calculate days late
                    long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);

                    // Retrieve max duration from resource's rules
                    int maxDuration = resource.getMaxDuration();

                    // Determine penalty points (e.g., 10 points per day late, scaled by max duration)
                    int penaltyPoints = (int) daysLate * 10 / maxDuration;

                    // Apply penalty to the user
                    setPenalty(getPenalty()+penaltyPoints);

                    System.out.println(name + " returned the resource late: " + resource.getTitle());
                    System.out.println("Penalty points added: " + penaltyPoints);
                } else {
                    System.out.println(name + " returned the resource on time: " + resource.getTitle());
                }

                borrowRecords.remove(record);
            } else {
                System.out.println("No borrow record found for the resource: " + resource.getTitle());
            }
        } else {
            System.out.println("Resource not found in borrowed list: " + resource.getTitle());
        }
    }
    
    
    /**
     * Adds penalty points to the user's total penalty.
     *
     * @param points the penalty points to add
     */
    
    /*public void addPenaltyPoints(int points) {
        this.penalty += points; // Increment the penalty points
        System.out.println("Penalty points updated for " + getName() + ". Total penalty: " + this.penalty);
    }*/

    /**
     * Reduces penalty points for the user, ensuring the penalty doesn't go below zero.
     *
     * @param points the number of penalty points to remove
     */
    public void reducePenaltyPoints(int points) {
        penalty = Math.max(0, penalty - points); // Reduce penalty but don't go below 0
        System.out.println(name + "'s penalty points reduced. Current penalty: " + penalty);
    }





    /**
     * Returns a reserved resource (LibraryResource) for the user. If the resource is returned late, the penalty is updated.
     * The resource is removed from the reserved and borrowed lists accordingly.
     * 
     * @param resource the resource to return
     * @param isLate true if the resource is returned late, false otherwise
     */
    // Return a reserved resource
    public void returnResource(LibraryResource resource, boolean isLate) {
        if (reservedResources.contains(resource)) {
            reservedResources.remove(resource);
            
        }
        if(borrowedResources.contains(resource))
        {
        	borrowedResources.remove(resource);
        	borrowedBooks.remove((Book) resource) ;
        }
        
        if(isLate)
        {
        	penalty+=10;
        	System.out.println(name+" returned the resource late and thus has a total penalty of "+penalty+" in his account!");
        }
   
    }

    
    /**
     * Reserves a resource (LibraryResource) for the user, provided the user is not under penalty and the resource is available.
     * The resource is added to the user's reserved list and marked as unavailable for others to reserve.
     * 
     * @param resource the resource to reserve
     */
    public void reserveResource(LibraryResource resource) {

    	
        int penaltyThreshold = 50; // Define a penalty threshold (example value)

        // Check if the user is under penalty
        if (penalty >= penaltyThreshold) {
            System.out.println("Reservation denied for " + name + ". Penalty points: " + penalty);
            return; // Exit the method if penalty exceeds the threshold
        }

        // Proceed to reserve the resource
        if (resource != null && canReserveResource(resource)) {
            // Add the resource to the reserved resources list for the user
            reservedResources.add(resource);
            // Mark the resource as unavailable for others to reserve
            resource.setAvailable(false); // Mark as reserved

            // Create a reservation record (this can include the date of reservation, etc.)
            ReservationRecord record = new ReservationRecord(resource, LocalDateTime.now(), resource.getRules().calculateReservationDueDate(this, resource));
            reservationRecords.add(record);

            // Add the user to the waiting list if applicable (for example, in case the resource becomes available in the future)
            if (resource instanceof Book) {
            //    ((Book) resource).getWaitingList().add(this);
            }

            //System.out.println(name + " reserved the resource: " + resource.getTitle());
        } else {
            System.out.println(name + " could not reserve the resource: " + resource.getTitle());
        }
    }

    
    /**
     * Renews a borrowed resource for the user, provided the user is not under penalty and the resource can be renewed.
     * The renewal process is checked using the resource's rules.
     * 
     * @param resource the resource to renew
     * @param renewCount the number of renewals requested
     */
    // Renew a borrowed resource
    public void renewResource(LibraryResource resource, int renewCount) {
    	int penaltyThreshold = 50;
        if (penalty >= penaltyThreshold) {
            System.out.println("Renewal denied for " + name + " due to high penalty points: " + penalty);
            return;
        }
       
        if (borrowedResources.contains(resource) && resource.getRules().canBeRenewed(this, renewCount)) {
        
           System.out.println(name + " renewed the resource: " + resource.getTitle());
        } else {
            System.out.println("Renewal not allowed for the resource: " + resource.getTitle());
        }
    }


    
    /**
     * Retrieves the borrow record for a given resource.
     * 
     * @param resource the resource whose borrow record is to be fetched
     * @return the borrow record for the resource, or null if no record exists
     */

    // Get Borrow Record for a Resource
    public BorrowRecord getBorrowRecordForResource(LibraryResource resource) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getResource().equals(resource)) {
                return record;
            }
        }
        return null;
    }

    
    /**
     * Applies a penalty of 10 days to the user for late returns.
     * The penalty is incremented, and a log message is printed.
     */
    // Apply Penalty
    public void applyPenalty() {
        penalty += 10;  // Increment penalty days (this can be customized)
        penalties.add("Penalty applied for late return");
        System.out.println(name + " has incurred a penalty of " + penalty + " days.");
    }


    /**
     * Checks if the user can borrow a resource based on penalty status and other conditions.
     *
     * @param resource the resource to check
     * @return true if the user can borrow the resource, false otherwise
     */
    // Check if the user can borrow a resource
    public boolean canBorrowResource(LibraryResource resource) {
        if (resource.getRules().validateUser(this, resource) && resource.validateDuration(this, resource.getMaxDuration())) {
           
            return true;
        }
        return false;
    }

    
    /**
     * Returns the faculty name to which the user belongs.
     * 
     * @return the user's faculty name
     */
    public String getFaculty() {
        return this.faculty.getName();
    }

    /**
     * Sets the list of borrowed resources for the user.
     * 
     * @param borrowedResources the list of borrowed resources to set
     */
    public void setBorrowed(List<LibraryResource> borrowedResources) {
        this.borrowedResources = borrowedResources;
    }

   
    /**
     * Checks if the user can reserve a resource.
     *
     * @param resource the resource to check
     * @return true if the user can reserve the resource, false otherwise
     */
    
    
    // Check if the user can reserve a resource
    public boolean canReserveResource(LibraryResource resource) {
        if (resource.getRules().validateUser(this, resource)) {
            return true;
        }
        return false;
    }

    /**
     * Checks if the user can reserve resources.
     *
     * @return true if the user can reserve resources, false otherwise
     */
    // Can Reserve Book
    public boolean canReserve() {
        return true; // For simplicity, assume any user can reserve
    }

    /**
     * Checks if the user can return the given resource based on the resource's rules.
     * 
     * @param resource the resource to check
     * @return true if the user can return the resource, false otherwise
     */
    // Can Return Resource
    public boolean canReturnResource(LibraryResource resource) {
        return resource.getRules().validateUser(this, resource);
    }

    /**
     * Gets the list of borrowed resources by the user.
     *
     * @return the list of borrowed resources
     */
    // Get Borrowed Resources
    public List<LibraryResource> getBorrowedResources() {
        return borrowedResources;
    }

    /**
     * Returns the list of books currently borrowed by the user.
     * 
     * @return the list of borrowed books
     */
    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    /**
     * Gets the list of reserved resources by the user.
     *
     * @return the list of reserved resources
     */
    // Get Reserved Resources
    public List<LibraryResource> getReservedResources() {
        return reservedResources;
    }
    
    
    /**
     * Returns the list of resources that have been returned by the user.
     * 
     * @return the list of returned resources
     */
    public List<LibraryResource> getReturnHistory() {
        return returnHistory;
    }

    /**
     * Sets the penalty for the user.
     * 
     * @param days the number of penalty days to set
     */
    // Set Penalty
    public void setPenalty(int days) {
        this.penalty = days;
        System.out.println("Penalty set for " + this.name + ": " + days + " days.");
    }

    
    /**
     * Retrieves the current penalty for the user.
     * 
     * @return the user's current penalty
     */
    // Get Penalty
    public int getPenalty() {
        return penalty;
    }

    
    /**
     * Gets the name of the user.
     *
     * @return the name of the user
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the address of the user.
     * 
     * @return the user's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the user.
     *
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    
    /**
     * Returns the unique ID of the user.
     * 
     * @return the user's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the university to which the user belongs.
     * 
     * @return the user's university
     */
    public University getUniversity() {
        return university;
    }

    /**
     * Checks if the user is logged in.
     *
     * @return true if the user is logged in, false otherwise
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }

    /**
     * Sets the login status of the user.
     * 
     * @param loggedIn true if the user is logged in, false otherwise
     */
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }
    
    /**
     * Returns the password of the user.
     * 
     * @return the user's password
     */
    public String getPassword()
    {
    	return password;
    }


    /**
     * Gets the email of the user.
     *
     * @return the email of the user
     */
	public String getEmail() {
		// TODO Auto-generated method stub
		return email;
	}
	
    /**
     * Gets the faculty of the user.
     *
     * @return the faculty associated with the user
     */
	public Faculty get_faculty()
	{
		return faculty;
	}
	
	
	/**
	 * Compares this user to another object for equality. Equality is based on the user's email address.
	 * 
	 * @param obj the object to compare with
	 * @return true if the objects are equal (same email), false otherwise
	 */
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) {
	        return true; // Same reference
	    }
	    if (obj == null || getClass() != obj.getClass()) {
	        return false; // Null or different class
	    }
	    User other = (User) obj; // Safe cast after class check
	    // Equality is based solely on email
	    return email.equals(other.email);


	}

	   /**
     * gets the phone number of the user.
     *
     * @return phoneNumber the phone number to get
     */
	public String getPhoneNumber() {
		return phoneNumber;
	}

	   /**
     * Sets the phone number of the user.
     *
     * @param phoneNumber the phone number to set
     */

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	/**
	 * Returns the list of books currently reserved by the user.
	 * 
	 * @return the list of reserved books
	 */
	public List<Book> getReservedBooks() {
		return reservedBooks;
	}


    /**
     * Sets the reserved books for the user.
     *
     * @param reservedBooks the reserved books to set
     */
	public void setReservedBooks(List<Book> reservedBooks) {
		this.reservedBooks = reservedBooks;
	}
	
    // Abstract method to be implemented by Student and Professor
	/**
	 * Abstract method to check if a user can access a specific library resource.
	 * This method should be implemented by subclasses (e.g., Student, Professor) to define the access rules.
	 * 
	 * @param resource the library resource to check access for
	 * @return true if the user can access the resource, false otherwise
	 */
	
    public abstract boolean canAccessResource(LibraryResource resource);
    /**
     * Abstract method to check if a user can borrow a specific book.
     * This method should be implemented by subclasses (e.g., Student, Professor) to define the borrowing rules.
     * 
     * @param book the book to check borrowing eligibility for
     * @return true if the user can borrow the book, false otherwise
     */
    public abstract boolean canBorrowBook(Book book);
}
