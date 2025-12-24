
/**
 * Represents a meeting room resource in the library system.
 * Inherits from the LibraryResource class and includes functionality specific to meeting rooms,
 * such as checking if a meeting room can be reserved and its renewal behavior.
 */
public class MeetingRoom extends LibraryResource {
    private String location;  // Location of the meeting room
    private String phoneNumber;  // Contact phone number for the meeting room
    private boolean isAvailable;

    /**
     * Constructs a MeetingRoom with specified title, location, availability status, phone number, and rules.
     * Sets the due date to null as meeting rooms do not have a due date.
     * 
     * @param title the title of the meeting room
     * @param location the location of the meeting room
     * @param isAvailable the availability status of the meeting room
     * @param phoneNumber the contact phone number for the meeting room
     * @param rules the specific rules for reserving the meeting room
     */
    
    public MeetingRoom(String title, String location, boolean isAvailable, String phoneNumber, MeetingRoomRules rules) {
        // Passing null for dueDate as meeting rooms don't have a dueDate.
        super(title, isAvailable, rules, null);  // Meeting room is available by default
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Checks if the given user is eligible to reserve the meeting room.
     * Meeting rooms can be reserved by students or professors.
     * 
     * @param user the user requesting to reserve the meeting room
     * @return true if the user is a Student or Professor, false otherwise
     */
    @Override
    public boolean canBeReserved(User user) {
        // Meeting rooms can be reserved by students and professors
        return user instanceof Student || user instanceof Professor;
    }

    /**
     * Checks if the meeting room can be renewed. 
     * Meeting rooms cannot be renewed.
     * 
     * @param user the user attempting to renew the meeting room
     * @return false since meeting rooms cannot be renewed
     */
    @Override
    public boolean canBeRenewed(User user) {
        // Meeting rooms cannot be renewed
        return false;
    }

    /**
     * Gets the location of the meeting room.
     * 
     * @return the location of the meeting room
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets the location of the meeting room.
     * 
     * @param location the location to be set for the meeting room
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Gets the phone number for the meeting room.
     * 
     * @return the phone number for the meeting room
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number for the meeting room.
     * 
     * @param phoneNumber the phone number to be set for the meeting room
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    /**
     * Returns a string representation of the MeetingRoom.
     * 
     * @return a string containing the title, location, availability status, phone number, and rules of the meeting room
     */
    @Override
    public String toString() {
        return "MeetingRoom - " +
                "title='" + getTitle() + '\'' +
                ", location='" + location + '\'' +
                ", isAvailable=" + isAvailable() +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", rules=" + getRules().toString() +
                '}';
    }

}
