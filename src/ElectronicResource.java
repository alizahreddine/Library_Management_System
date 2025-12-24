import java.time.LocalDateTime;

/**
 * Represents an electronic resource in the library system.
 * This class extends {@link LibraryResource} and adds specific attributes and behaviors
 * for electronic resources such as brand information.
 */
public abstract class ElectronicResource extends LibraryResource {
    private String brand;

    /**
     * Constructs a new ElectronicResource instance with specified details.
     *
     * @param brand       the brand of the electronic resource
     * @param title       the title of the resource
     * @param isAvailable the availability status of the resource
     * @param rules       the rules associated with the resource
     * @param dueDate     the due date for borrowing the resource
     */
    public ElectronicResource(String brand, String title, boolean isAvailable, Rules rules, LocalDateTime dueDate) {
        super(title, isAvailable, rules, dueDate); // Calls the parent constructor
        this.brand = brand;
    }

    /**
     * Retrieves the brand of the electronic resource.
     *
     * @return the brand of the resource
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Returns a string representation of the electronic resource.
     *
     * @return a string containing the brand and availability status of the resource
     */
    @Override
    public String toString() {
        return "Brand: " + brand + ", Available: " + isAvailable(); // Uses the inherited isAvailable method
    }
}
