
import java.util.Date;

/**
 * Represents a reservation time for a specific user, including the start and end times of the reservation.
 * This class helps track and check if a reservation time overlaps with another time range.
 */
class ReservationTime {
 private User user;
 private Date startTime;
 private Date endTime;

 /**
  * Constructs a new ReservationTime with the specified user, start time, and end time.
  * 
  * @param user the user who made the reservation
  * @param startTime the start time of the reservation
  * @param endTime the end time of the reservation
  */
 public ReservationTime(User user, Date startTime, Date endTime) {
     this.user = user;
     this.startTime = startTime;
     this.endTime = endTime;
 }

 /**
  * Checks if the reservation time overlaps with another time period.
  * 
  * @param start the start time of the new reservation period
  * @param end the end time of the new reservation period
  * @return true if the new reservation period overlaps with the existing reservation time, false otherwise
  */
 public boolean overlaps(Date start, Date end) {
     return start.before(endTime) && end.after(startTime);
 }

 /**
  * Returns a string representation of the ReservationTime object.
  * The string includes the user, start time, and end time of the reservation.
  * 
  * @return a string describing the reservation time
  */
@Override
public String toString() {
	return "Reservation user:" + user + ", startTime:" + startTime + ", endTime:" + endTime + ".";
}
 
}
