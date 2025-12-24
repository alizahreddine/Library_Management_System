import java.util.*;
import java.util.stream.Collectors;

/**
 * The AdminAccount class provides functionality for an administrator
 * to manage library resources, users, schedules, and rules in the library system.
 * This includes adding, updating, and deleting resources, creating usage rules,
 * and managing borrowing and return logs.
 * 
 * Dependencies:
 * - Library
 * - Book
 * - User
 * - Faculty
 * - TimeSlot
 * - LibraryResource
 * - Rules (and its subclasses such as TabletRules, PCRules, etc.)
 * 
 * 
 */
public class AdminAccount {
    private String name;
    private List<TimeSlot> schedule;
    private String email;
    private Library library;
    private List<Book> books;
    private List<User> users;
    private Faculty faculty;

    /**
     * Constructs an AdminAccount instance with a specified name, email, library, and faculty.
     * 
     * @param name    the name of the administrator
     * @param email   the email address of the administrator
     * @param library the library associated with the administrator
     * @param faculty the faculty associated with the administrator
     */
    
    public AdminAccount(String name, String email,Library library, Faculty faculty) {
        this.name = name;
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.schedule = new ArrayList<>();
        this.setEmail(email);
        this.library = library;
        this.faculty = faculty;
    }

    
    /**
     * Adds a book to the library and the admin's book list.
     * 
     * @param book the book to be added
     */
    
    public void addBook(Book book) {
        books.add(book);
        library.addResource(book);
        library.addBook(book);
        System.out.println("Book added: " + book.getTitle());
    }
    
    /**
     * Adds a PC to the library.
     * 
     * @param pc      the PC to be added
     * @param library the library to which the PC is added
     */
    public void addPCToLibrary(PC pc, Library library) {
        library.addResource(pc);
        System.out.println("Admin " + name + " added a PC: " + pc.getTitle());
    }

    /**
     * Adds a tablet to the library.
     * 
     * @param tablet  the tablet to be added
     * @param library the library to which the tablet is added
     */
    public void addTabletToLibrary(Tablet tablet, Library library) {
        library.addResource(tablet);
        System.out.println("Admin " + name + " added a Tablet: " + tablet.getTitle());
    }

    /**
     * Adds a meeting room to the library.
     * 
     * @param meetingRoom the meeting room to be added
     * @param library     the library to which the meeting room is added
     */
    public void addMeetingRoomToLibrary(MeetingRoom meetingRoom, Library library) {
        library.addResource(meetingRoom);
        System.out.println("Admin " + name + " added a Meeting Room: " + meetingRoom.getTitle());
    }

    /**
     * Updates the details of a book identified by its ISBN.
     * 
     * @param isbn        the ISBN of the book to update
     * @param title       the new title of the book
     * @param description the new description of the book
     */
    public void updateBook(String isbn, String title, String description) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.setTitle(title);
                book.setDescription(description);
                System.out.println("Book updated: " + title);
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    
    /**
     * Deletes a book identified by its ISBN from the library and admin's book list.
     * 
     * @param isbn the ISBN of the book to delete
     */
    public void deleteBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
        System.out.println("Book with ISBN " + isbn + " deleted.");
    }

    /**
     * Displays all books in the admin's book list.
     */
    public void viewAllBooks() {
        System.out.println("All books in inventory:");
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle() + ", ISBN: " + book.getIsbn() + ", Author: " + book.getAuthor());
        }
    }

    /**
     * Adds a user to the admin's user list, faculty, and university.
     * 
     * @param user the user to be added
     */
    public void addUser(User user) {
        users.add(user);
        faculty.addUser(user);
        faculty.getUniversity().addUser(user);
        System.out.println("User added: " + user.getName());
    }

    /**
     * Displays all users managed by the admin.
     */
    public void viewAllUsers() {
        System.out.println("All users:");
        for (User user : users) {
            System.out.println("Name: " + user.getName() + ", Faculty: " + user.getFaculty() + ", Email: " + user.getEmail());
        }
    }

    /**
     * Displays borrow and return logs for all users.
     */
    public void viewBorrowReturnLogs() {
        System.out.println("Borrow and return logs:");
        for (User user : users) {
            System.out.println("User: " + user.getName());
            System.out.println("Borrowed resources: " + user.getBorrowedResources().stream().map(LibraryResource::getTitle).collect(Collectors.joining(", ")));
            System.out.println("Returned resources: " + user.getReturnHistory().stream().map(LibraryResource::getTitle).collect(Collectors.joining(", ")));
        }
    }

    /**
     * Displays the most popular books based on borrow frequency.
     */
    public void viewPopularBooks() {
        Map<Book, Long> bookFrequency = books.stream()
                .collect(Collectors.groupingBy(book -> book, Collectors.counting()));

        System.out.println("Popular books:");
        bookFrequency.entrySet().stream()
                .sorted(Map.Entry.<Book, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(entry -> System.out.println("Book: " + entry.getKey().getTitle() + ", Times Borrowed: " + (entry.getValue()-1)));
    }

    /**
     * Displays the users who borrow resources most frequently.
     */
    public void viewFrequentUsers() {
        System.out.println("Frequent users:");
        users.stream()
                .sorted(Comparator.comparingInt(user -> -user.getBorrowedResources().size()))
                .limit(5)
                .forEach(user -> System.out.println("User: " + user.getName() + ", Books Borrowed: " + user.getBorrowedResources().size()));
    }

    /**
     * Displays a list of overdue books for all users.
     */
    public void viewOverdueBooks() {
        System.out.println("Overdue books:");
        for (User user : users) {
            for (Book book : user.getBorrowedBooks()) {
                if (book.isLate()) {
                    System.out.println("User: " + user.getName() + " has overdue book: " + book.getTitle());
                }
            }
        }
    }
    
  
    
    /**
     * Adds a time slot to the admin's schedule.
     * 
     * @param timeSlot the time slot to be added
     */ 
    public void addTimeSlot(TimeSlot timeSlot) {
        schedule.add(timeSlot);
        System.out.println("Time Slot added: " + timeSlot);
    }

    /**
     * Removes a time slot from the admin's schedule.
     * 
     * @param timeSlot the time slot to be removed
     */
    public void removeTimeSlot(TimeSlot timeSlot) {
        schedule.remove(timeSlot);
        System.out.println("Time Slot removed: " + timeSlot);
    }

    /**
     * Displays the admin's schedule.
     */
    public void viewSchedule() {
        if (schedule.isEmpty()) {
            System.out.println("No scheduled time slots.");
        } else {
            System.out.println("Admin's Schedule:");
            for (TimeSlot timeSlot : schedule) {
                System.out.println(timeSlot);
            }
        }
    }
    

    /**
     * Creates and returns new rules for tablets.
     * 
     * @param description             the rule description
     * @param maxDuration             the maximum duration for borrowing
     * @param isRenewable             whether the rule allows renewals
     * @param isAvailableForAllUsers  whether the rule is applicable to all users
     * @param isBorrowable            whether the resource is borrowable
     * @return the newly created TabletRules
     */
    public TabletRules createTabletRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean p ,boolean s, boolean p1, boolean s1) {
        TabletRules newRule = new TabletRules(description, maxDuration, isRenewable, isAvailableForAllUsers, isBorrowable, p,s,p1,s1);
        System.out.println("Admin " + name + " created a new rule: " + description);
        return newRule;
    }
    
    /**
     * Creates and returns new rules for PC's.
     * 
     * @param description             the rule description
     * @param maxDuration             the maximum duration for borrowing
     * @param isRenewable             whether the rule allows renewals
     * @param isAvailableForAllUsers  whether the rule is applicable to all users
     * @param isBorrowable            whether the resource is borrowable
     * @return the newly created PCRules
     */
    public PCRules createPCRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean p, boolean s, boolean p2, boolean s2) {
        PCRules newRule = new PCRules(description, maxDuration, isRenewable, isAvailableForAllUsers, isBorrowable,p,s, p2, s2);
        System.out.println("Admin " + name + " created a new rule: " + description);
        return newRule;
    }
    
    /**
     * Creates and returns new rules for meeting rooms.
     * 
     * @param description             the rule description
     * @param maxDuration             the maximum duration for borrowing
     * @param isRenewable             whether the rule allows renewals
     * @param isAvailableForAllUsers  whether the rule is applicable to all users
     * @param isBorrowable            whether the resource is borrowable
     * @return the newly created MeetingRoomRules
     */
    public MeetingRoomRules createMeetingRoomRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean p, boolean s) {
        MeetingRoomRules newRule = new MeetingRoomRules(description, maxDuration, isRenewable, isAvailableForAllUsers, isBorrowable, p ,s);
        System.out.println("Admin " + name + " created a new rule: " + description);
        return newRule;
    }

    /**
     * Creates and returns new rules for eBooks.
     * 
     * @param description             the rule description
     * @param maxDuration             the maximum duration for borrowing
     * @param isRenewable             whether the rule allows renewals
     * @param isAvailableForAllUsers  whether the rule is applicable to all users
     * @param isBorrowable            whether the resource is borrowable
     * @return the newly created eBookRules
     */
    public eBookRules createEBookRules(String description, int maxDuration, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, boolean p, boolean s) {
        eBookRules newRule = new eBookRules(description, maxDuration, isRenewable, isAvailableForAllUsers, isBorrowable, p,s);
        System.out.println("Admin " + name + " created a new eBook rule: " + description);
        return newRule;
    }

    /**
     * Creates and returns new rules for Physical Books.
     * 
     * @param description             the rule description
     * @param maxDuration             the maximum duration for borrowing
     * @param isRenewable             whether the rule allows renewals
     * @param isAvailableForAllUsers  whether the rule is applicable to all users
     * @param isBorrowable            whether the resource is borrowable
     * @return the newly created PhysicalBookRules
     */
    public PhysicalBookRules createPhysicalBookRules(String description, boolean isRenewable, boolean isAvailableForAllUsers, boolean isBorrowable, int x, int y, boolean p, boolean s) {
        PhysicalBookRules newRule = new PhysicalBookRules(description, isRenewable, isAvailableForAllUsers, isBorrowable, x,y, p,s);
        System.out.println("Admin " + name + " created a new Physical Book rule: " + description);
        return newRule;
    }

    /**
     * Assigns a set of rules to a library resource.
     * 
     * @param resource the library resource to which the rules are assigned
     * @param rules    the rules to assign
     */
    public void assignRulesToResource(LibraryResource resource, Rules rules) {
        resource.setRules(rules);
        System.out.println("Admin " + name + " assigned rules to " + resource.getTitle());
    }

    /**
     * Gets the admin's email.
     * 
     * @return the email of the admin
     */

	public String getEmail() {
		return email;
	}

    /**
     * Sets the admin's email.
     * 
     * @param email the new email for the admin
     */
	public void setEmail(String email) {
		this.email = email;
	}
    

   
    
    /**
     * Gets the admin's name.
     * 
     * @return the name of the admin
     */
    public String getName()
    {
    	return name;
    }
  
}

