/**
 * Represents a Professor in the system, extending the User class to provide specific behavior 
 * for professors in relation to borrowing books and accessing resources.
 */
public class Professor extends User {
    private String rank; // Professor or Lecturer

    /**
     * Constructs a new Professor object with the specified properties.
     * 
     * @param name the name of the professor
     * @param address the address of the professor
     * @param phoneNumber the phone number of the professor
     * @param email the email address of the professor
     * @param faculty the faculty to which the professor belongs
     * @param id the unique ID for the professor
     * @param penalty the penalty points for the professor (if any)
     * @param password the password for the professor's account
     * @param rank the rank of the professor (e.g., "Professor" or "Lecturer")
     * @param university the university to which the professor belongs
     */
    public Professor(String name, String address, String phoneNumber, String email, Faculty faculty, String id, int penalty, String password, String rank, University university) {
        super(name, address, phoneNumber, email, faculty, id, password, university);
        this.rank = rank;
    }

    /**
     * Returns the rank of the professor.
     * 
     * @return the rank of the professor (e.g., "Professor" or "Lecturer")
     */
    public String getRank() {
        return rank;
    }

    
    /**
     * Determines if the professor can borrow the specified book. Professors can borrow books
     * for 7 days and may have renewal privileges based on the book's rules.
     * 
     * @param book the book that the professor is attempting to borrow
     * @return true, indicating that the professor is allowed to borrow books (unless restricted by rules)
     */
    @Override
    public boolean canBorrowBook(Book book) {
        // Professors can borrow books for 7 days and can renew once
        return true; // Assume professors have permission to borrow all books unless rules specify otherwise
    }

    /**
     * Returns a string representation of the professor, including their name and rank.
     * 
     * @return a string representing the professor's name and rank
     */
    @Override
    public String toString() {
        return "Professor: " + getName() + " (Rank: " + rank + ")";
    }
    
    /**
     * Checks if the professor can access the specified library resource. The access permission
     * is determined by the resource's own rules.
     * 
     * @param resource the library resource that the professor is attempting to access
     * @return true if the professor can access the resource, false otherwise
     */
    @Override
    public boolean canAccessResource(LibraryResource resource) {
        return resource.canAccess(this);  // Check if the professor can access the resource
    }

  
}
