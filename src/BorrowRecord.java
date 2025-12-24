import java.time.LocalDateTime;

/**
 * Represents a record of a borrowed library resource, including details such as the resource, 
 * borrow date, due date, and whether the borrowing is overdue.
 */

public class BorrowRecord {
    private LibraryResource resource;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private boolean isLate;

    /**
     * Constructs a new borrow record with the specified resource, borrow date, and due date.
     *
     * @param resource   the library resource being borrowed
     * @param borrowDate the date and time when the resource was borrowed
     * @param dueDate    the date and time by which the resource must be returned
     */
    public BorrowRecord(LibraryResource resource, LocalDateTime borrowDate, LocalDateTime dueDate) {
        this.resource = resource;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.isLate = false;
    }

    /**
     * Retrieves the library resource associated with this borrow record.
     *
     * @return the borrowed library resource
     */
    public LibraryResource getResource() {
        return resource;
    }

    /**
     * Retrieves the date and time when the resource was borrowed.
     *
     * @return the borrow date and time
     */
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    /**
     * Retrieves the due date and time for returning the borrowed resource.
     *
     * @return the due date and time
     */
    public LocalDateTime getDueDate() {
        return dueDate;
    }

    /**
     * Checks whether the borrowed resource is overdue.
     *
     * @return {@code true} if the resource is overdue, {@code false} otherwise
     */
    public boolean isLate() {
        return isLate;
    }

    /**
     * Marks the borrow record as late, indicating that the resource has not been returned by the due date.
     */
    public void markAsLate() {
        this.isLate = true;
    }

    /**
     * Extends the due date for returning the borrowed resource by a specified number of days.
     *
     * @param extraDays the number of extra days to extend the due date
     */
    public void extendDueDate(int extraDays) {
        this.dueDate = this.dueDate.plusDays(extraDays);
    }
}
