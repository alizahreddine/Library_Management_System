import java.time.LocalDateTime;

/**
 * Represents an electronic book (eBook) in the library system, extending the {@link Book} class.
 * eBooks have a specific format (e.g., PDF, ePub) and cannot be reserved or renewed.
 */
public class eBook extends Book {
    private String format; // e.g., PDF, ePub

    /**
     * Constructs a new eBook with the specified details.
     *
     * @param title       the title of the eBook
     * @param description a brief description of the eBook
     * @param author      the author of the eBook
     * @param isbn        the ISBN of the eBook
     * @param format      the format of the eBook (e.g., PDF, ePub)
     * @param dueDate     the due date for borrowing the eBook
     * @param library     the library that owns the eBook
     * @param year        the publication year of the eBook
     * @param rules       the borrowing rules specific to the eBook
     * @param genre       the genre of the eBook
     */
    public eBook(String title, String description, String author, String isbn, String format, LocalDateTime dueDate, Library library, int year, eBookRules rules, String genre) {
        // Call to the super constructor with correct arguments
        super(title, description, author, isbn, library, rules, year, dueDate, genre); // true for availability, passed dueDate
        this.format = format;
    }

    /**
     * Determines whether the eBook can be reserved.
     *
     * @param user the user attempting to reserve the eBook
     * @return {@code false} because eBooks cannot be reserved
     */
    @Override
    public boolean canBeReserved(User user) {
        // eBooks cannot be reserved in this system
        return false;
    }

    /**
     * Determines whether the eBook can be renewed.
     *
     * @param user the user attempting to renew the eBook
     * @return {@code false} because eBooks cannot be renewed
     */
    @Override
    public boolean canBeRenewed(User user) {
        // eBooks cannot be renewed
        return false;
    }

    /**
     * Retrieves the format of the eBook.
     *
     * @return the format of the eBook (e.g., PDF, ePub)
     */
    public String getFormat() {
        return format;
    }

    /**
     * Sets the format of the eBook.
     *
     * @param format the format to set (e.g., PDF, ePub)
     */
    public void setFormat(String format) {
        this.format = format;
    }
    

    /**
     * Returns a string representation of the eBook, including its details.
     *
     * @return a string representation of the eBook
     */
    @Override
    public String toString() {
        return "eBook - " +
                "title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", author='" + getAuthor() + '\'' +
                ", isbn='" + getIsbn() + '\'' +
                ", format='" + format + '\'' +
                ", dueDate=" + getDueDate() +
                ", library=" + getLibrary().getName() +
                ", year=" + getPublicationYear() +
                ", rules=" + getRules().toString() +
                '}';
    }

}
