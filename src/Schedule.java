/**
 * The Schedule class represents a time slot with a starting time and an ending time.
 * It is used to define a schedule or an appointment duration.
 */
public class Schedule {

	private int starting_time;
	private int ending_time;
	
	/**
     * Constructs a Schedule with the given starting time and ending time.
     *
     * @param s the ending time of the schedule (in hours or minutes)
     * @param t the starting time of the schedule (in hours or minutes)
     */
	public Schedule(int s, int t)
	{
		starting_time = t;
		ending_time = s;
	}
	
}
