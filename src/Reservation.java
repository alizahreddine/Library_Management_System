
import java.util.LinkedList;
//import java.util.Queue;

/**
 * Represents a reservation for a specific book identified by its ISBN.
 * The reservation includes a waiting list of users who have expressed interest in borrowing the book.
 */
public class Reservation {
 private String isbn;
 //private Queue<User> waitingList;

 /**
  * Constructs a new Reservation object for the specified book ISBN.
  * Initializes the waiting list as an empty queue.
  * 
  * @param isbn the ISBN of the book being reserved
  */
 public Reservation(String isbn) {
     this.isbn = isbn;
 //    this.waitingList = new LinkedList<>();
 }

 
 /**
  * Adds a user to the waiting list for the reserved book if they are not already on it.
  * 
  * @param user the user to be added to the waiting list
  */
 /*public void addUser(User user) {
     if (!waitingList.contains(user)) {
         waitingList.add(user);
     }
 }*/

 
 /**
  * Returns the next user in the waiting list and removes them from the list.
  * This method serves to process the next user who can borrow the book.
  * 
  * @return the next user in the waiting list, or null if the list is empty
  */
 /*public User getNextUser() {
  //   return waitingList.poll();
 }
*/
 
 /**
  * Gets the ISBN of the book associated with this reservation.
  * 
  * @return the ISBN of the reserved book
  */
 // Getters and Setters
 public String getIsbn() { return isbn; }
 
 /**
  * Returns the list of users who are currently waiting for a resource.
  * This method retrieves the queue of users who are waiting for a specific resource
  * to become available. The queue may be ordered based on the order of reservation
  * or any other waiting logic defined.
  *
  * @return a {@link Queue} of {@link User} objects representing the users waiting for the resource
  */
 /*public Queue<User> getWaitingList()
 {
	 return waitingList; 
	 }*/
}
