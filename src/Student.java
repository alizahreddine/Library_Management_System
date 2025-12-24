/**
 * Represents a student user in the library system.
 * This class extends {@link User} and provides specific behaviors and rules
 * applicable to students.
 */

public class Student extends User {
	

    /**
     * Constructs a new Student instance with specified details.
     *
     * @param name       the name of the student
     * @param address    the address of the student
     * @param phoneNumber the phone number of the student
     * @param email      the email of the student
     * @param faculty    the faculty the student belongs to
     * @param id         the unique ID of the student
     * @param penalty    the penalty points associated with the student
     * @param password   the password for the student's account
     * @param university the university the student is enrolled in
     */
    public Student(String name, String address, String phoneNumber, String email, Faculty faculty, String id, int penalty, String password, University university) {
        super(name, address, phoneNumber, email, faculty, id, password, university );
    }

    
    /**
     * Determines whether the student can borrow a specific book.
     * 
     * @param book the {@link Book} to be borrowed
     * @return {@code true} if the student can borrow the book; otherwise {@code false}
     */
    @Override
    public boolean canBorrowBook(Book book) {
        // Students can borrow books for 3 days, no renewal
        return true; // Assume students have permission to borrow all books unless rules specify otherwise
    }

    /**
     * Returns a string representation of the student.
     *
     * @return a string containing the student's name
     */
    @Override
    public String toString() {
        return "Student: " + getName();
    }
    
    /**
     * Determines whether the student can access a specific library resource.
     *
     * @param resource the {@link LibraryResource} to be accessed
     * @return {@code true} if the student can access the resource; otherwise {@code false}
     */
    @Override
    public boolean canAccessResource(LibraryResource resource) {
        return resource.canAccess(this);  // Check if the student can access the resource
    }
}
