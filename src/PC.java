import java.time.LocalDateTime;
/**
 * Represents a personal computer (PC) resource in the library system.
 * Inherits from the ElectronicResource class and includes additional properties and behaviors specific to PCs,
 * such as the lab room location where the PC is available, and its reservation and renewal rules.
 */


public class PC extends ElectronicResource {
    private String labRoom;

  
    /**
     * Constructs a new PC object with the specified properties.
     * 
     * @param brand the brand of the PC
     * @param labRoom the lab room where the PC is located
     * @param title the title of the PC resource
     * @param isAvailable the availability status of the PC
     * @param rules the rules associated with the PC
     * @param dueDate the due date for returning the PC (if applicable)
     */
    public PC(String brand, String labRoom, String title, boolean isAvailable, PCRules rules, LocalDateTime dueDate) {
        super(brand, title, isAvailable, rules, dueDate);// Calls the parent constructor with all required arguments
        this.labRoom = labRoom;
    }

    /**
     * Gets the lab room where the PC is located.
     * 
     * @return the lab room of the PC
     */
    public String getLabRoom() {
        return labRoom;
    }

    /**
     * Sets the lab room where the PC is located.
     * 
     * @param labRoom the new lab room for the PC
     */
    public void setLabRoom(String labRoom) {
        this.labRoom = labRoom;
    }

    /**
     * Provides a string representation of the PC object, including its lab room.
     * 
     * @return a string representing the PC's properties, including the inherited properties and lab room location
     */
    @Override
    public String toString() {
        return "PC - " + super.toString() + ", Lab Room: " + labRoom;
    }

    /**
     * Determines whether the PC can be reserved by a user.
     * 
     * @param user the user attempting to reserve the PC
     * @return false, as PCs in a lab cannot be reserved
     */
    @Override
    public boolean canBeReserved(User user) {
        // PCs in a lab may not be reserved
        return false;
    }

    /**
     * Determines whether the PC can be renewed by a user.
     * 
     * @param user the user attempting to renew the PC
     * @return true, as PCs can be renewed
     */
    @Override
    public boolean canBeRenewed(User user) {
        // PCs can be renewed.
        return true;
    }
}
