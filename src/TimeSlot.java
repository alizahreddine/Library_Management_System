import java.time.LocalTime;

/**
 * Represents a time slot for a specific day, defined by a start time and an end time.
 * This class is useful for scheduling or defining availability for certain events or resources.
 */

public class TimeSlot {
    private String day;         // e.g., "Monday", "Tuesday", etc.
    private LocalTime startTime;
    private LocalTime endTime;

    /**
     * Constructs a TimeSlot object with a specified day, start time, and end time.
     *
     * @param day the day of the week (e.g., "Monday", "Tuesday", etc.)
     * @param startTime the start time of the time slot
     * @param endTime the end time of the time slot
     */
    public TimeSlot(String day, LocalTime startTime, LocalTime endTime) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /**
     * Returns the day of the week for the time slot.
     *
     * @return the day of the week (e.g., "Monday", "Tuesday", etc.)
     */
    public String getDay() {
        return day;
    }
    
    /**
     * Returns the start time of the time slot.
     *
     * @return the start time as a {@link LocalTime} object
     */

    public LocalTime getStartTime() {
        return startTime;
    }

    /**
     * Returns the end time of the time slot.
     *
     * @return the end time as a {@link LocalTime} object
     */
    public LocalTime getEndTime() {
        return endTime;
    }

    /**
     * Returns a string representation of the time slot in the format:
     * "Day: [day], Start Time: [startTime], End Time: [endTime]".
     *
     * @return a string representation of the time slot
     */
    @Override
    public String toString() {
        return "Day: " + day + ", Start Time: " + startTime + ", End Time: " + endTime;
    }
}
