import java.time.LocalDateTime;

/**
 * Represents a record for a reservation of a library resource (e.g., a book).
 * The record includes details such as the resource being reserved, the time the reservation was made, 
 * and the due date by which the resource must be picked up or the reservation expires.
 */
public class ReservationRecord {
    private LibraryResource resource;        // The resource being reserved (e.g., book)
    private LocalDateTime reservationTime;   // The time when the reservation was made
    private LocalDateTime dueDate;           // The date when the reservation expires or the resource must be picked up

    /**
     * Constructs a new ReservationRecord with the specified resource, reservation time, and due date.
     * 
     * @param resource the library resource being reserved (e.g., book)
     * @param reservationTime the time when the reservation was made
     * @param dueDate the date by which the resource must be picked up or the reservation expires
     */
    // Constructor to initialize the record
    public ReservationRecord(LibraryResource resource, LocalDateTime reservationTime, LocalDateTime dueDate) {
        this.resource = resource;
        this.reservationTime = reservationTime;
        this.dueDate = dueDate;
    }

    /**
     * Gets the library resource associated with this reservation.
     * 
     * @return the library resource being reserved
     */
    // Getter methods for each field
    public LibraryResource getResource() {
        return resource;
    }

    /**
     * Gets the time when the reservation was made.
     * 
     * @return the reservation time
     */
    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    
    /**
     * Gets the due date for the reservation, which is the date by which the resource must be picked up.
     * 
     * @return the due date of the reservation
     */
    public LocalDateTime getDueDate() {
        return dueDate;
    }

    /**
     * Sets the library resource for this reservation record.
     * 
     * @param resource the library resource to set
     */
    // Optional: Setter methods if you want to allow modifications later
    public void setResource(LibraryResource resource) {
        this.resource = resource;
    }

    /**
     * Sets the reservation time for this reservation record.
     * 
     * @param reservationTime the reservation time to set
     */
    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }


    /**
     * Sets the due date for this reservation record.
     * 
     * @param dueDate the due date to set
     */
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
}
