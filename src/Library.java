import java.util.ArrayList;

import java.util.List;
import java.util.Map.Entry;
import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * The Library class represents a library with various operations to manage books and resources.
 * It allows users to log in and out, borrow, return, reserve, and renew books and resources,
 * and ensures that rules are followed based on the user, the book, or the resource being handled.
 */
public class Library {
    
	
		private String name;
        private List<Book> allBooks;
        private List<Book> globallyBorrowedBooks; // Tracks all borrowed books
        private List<Book> globallyReturnedBooks; // Tracks all returned books
        private HashMap<Book, User> globallyReservedBooks = new HashMap<>();
        private Faculty faculty;  // Library is tied to a faculty
        private List<LibraryResource> resources;
        private List<Rules> rules;
        private List<User> blockedUsers;
        private List<User> loggedInUsers;
        private List<LibraryResource> availableResources = new ArrayList<>();
        private List<LibraryResource> borrowedResources = new ArrayList<>();
        private List<LibraryResource> returnedResources = new ArrayList<>();
        private HashMap<LibraryResource, User> ReservedResources = new HashMap<>();
        
        
     
        
        /**
         * Constructs a Library object with the given name and faculty.
         * 
         * @param name    the name of the library
         * @param faculty the faculty associated with the library
         */
        public Library(String name, Faculty faculty) {
        	this.name = name;
            this.allBooks = new ArrayList<>();
            this.globallyBorrowedBooks = new ArrayList<>();
            this.globallyReturnedBooks = new ArrayList<>();
            this.faculty = faculty;
            this.resources = new ArrayList<>();
            this.rules = new ArrayList<>();
            this.loggedInUsers = new ArrayList<>();
            this.availableResources = new ArrayList<>();
            this.borrowedResources = new ArrayList<>();
            this.returnedResources = new ArrayList<>();   
            this.blockedUsers = new ArrayList<>(); 
        }
        
        /**
         * Logs in a user to the library system.
         * 
         * @param user the user to log in
         */
        public void logInUser(User user) {
            if (!loggedInUsers.contains(user)) {
                loggedInUsers.add(user);
                System.out.println(user.getName() + " has logged in.");
            }
        }

        /**
         * Logs out a user from the library system.
         * 
         * @param user the user to log out
         */
        public void logOutUser(User user) {
            if (loggedInUsers.contains(user)) {
                loggedInUsers.remove(user);
                System.out.println(user.getName() + " has logged out.");
            }
        }

 
        /**
         * Displays all resources available in the library.
         */
        public void displayLibraryResources() {
            System.out.println("Library: " + name);
            for (LibraryResource resource : resources) {
                System.out.println("Resource: " + resource.getTitle() + ", Available: " + resource.isAvailable());
            }
        }

        /**
         * Checks if the user is allowed to access the library resources.
         * 
         * @param user the user to check
         * @return true if the user can access the library, false otherwise
         */
        public boolean canUserAccessLibrary(User user) {
            for (LibraryResource resource : resources) 
            {
                if (!resource.getRules().validateUser(user, resource)) {
                    return false;
                }
                if (!(user.get_faculty().equals(this.faculty) && user.getUniversity().equals(this.faculty.getUniversity()))) 
                {
                    return false;
                }
            }
            return true;
        }
        
        /**
         * Adds a new resource to the library.
         * 
         * @param resource the resource to add
         */
        public void addResource(LibraryResource resource) {
            resources.add(resource);
        }

        
        /**
         * Adds a book to the library's collection.
         * 
         * @param book the book to add
         */
        public void addBook(Book book) {
            allBooks.add(book);
            
        }
        
        /**
         * Allows a user to borrow a book from the library.
         * 
         * @param user the user borrowing the book
         * @param book the book being borrowed
         */
        public void borrowBook(User user, Book book) {
            // Check if the user belongs to the same faculty and university as the library
            if (user.getFaculty() != null && user.get_faculty().getName().equals(this.faculty.getName())) {
                if (user.getUniversity() != null && user.getUniversity().equals(this.faculty.getUniversity())) {
                    // Ensure the user is logged in
                    if (isUserLoggedIn(user) )
                    	if(!blockedUsers.contains(user))
                    	{
                        Rules rules = book.getRules(); // Assuming Book has a getRules() method
                        
                        // Check if the user is allowed to borrow the book, if the book is not globally borrowed or reserved, and if the book is reserved for the user
                        User reservedBy = globallyReservedBooks.get(book); // Assuming globallyReservedBooks is a map with books as keys and users as values
                        boolean isReservedForUser = (reservedBy != null && reservedBy.equals(user));
                        
                        if (rules.validateUser(user, book) && rules.canBeBorrowed(user, book) && 
                                !globallyBorrowedBooks.contains(book) && !globallyReservedBooks.containsKey(book) || isReservedForUser) {
                        	//globallyReservedBooks.get(book).equals(user)
                            // Proceed with borrowing the book
                            user.borrowBook(book);
                            globallyReservedBooks.put(book, user);
                            if(!globallyBorrowedBooks.contains(book))
                            	{
                            		globallyBorrowedBooks.add(book); // Mark the book as globally borrowed
                            	}
                            if(globallyReturnedBooks.contains(book))
                            {
                            	globallyReturnedBooks.remove(book);
                            }
                            book.setBorrowed(true); // Set the book as borrowed
                            book.setDueDate(rules.calculateDueDate(user)); // Set the due date based on rules
                            if(globallyReturnedBooks.contains(book))
                            {
                            	globallyReturnedBooks.remove(book);
                            }
                            System.out.println(user.getName() + " borrowed the book: " + book.getTitle());
                        } else {
                            if (isReservedForUser) {
                                System.out.println("You can borrow the reserved book: " + book.getTitle());
                            } else {
                                System.out.println("Cannot borrow the book: " + book.getTitle() + ". Rules not satisfied.");
                            }
                        }
                    	}
                    	else
                    	{
                    		System.out.println("You cannot borrow a book because you are on penalty. ");
                    } else {
                        System.out.println("Please log in to borrow books.");
                    }
                } else {
                    System.out.println("Access denied: User does not belong to the same university as this library's faculty.");
                }
            } else {
                System.out.println("Access denied: User does not belong to the same faculty as this library.");
            }
        }

        /**
         * Allows a user to return a borrowed book to the library.
         * 
         * @param user the user returning the book
         * @param book the book being returned
         */
        public void returnBook(User user, Book book, boolean isLate) {
            if (user.getFaculty() != null && user.get_faculty().getName().equals(this.faculty.getName())) {
                if (user.getUniversity() != null && user.getUniversity().equals(this.faculty.getUniversity()) ) {
                    if (isUserLoggedIn(user)) {
                        Rules rules = book.getRules(); // Assuming Book has a getRules() method
                        // Apply late penalty if applicable
                       
                        
                        if(isLate)
                        {
                        	rules.applyPenalty(user);
                        	 blockedUsers.add(user);
                        }
                        if(user.getBorrowedBooks().contains(book))
                        {
                        	
                        
                        user.returnBook(book, isLate);
                        if(!globallyReturnedBooks.contains(book))
                        {
                        	globallyReturnedBooks.add(book);
                        }
                        
                        globallyBorrowedBooks.remove(book);
                        globallyReservedBooks.remove(book);
                        book.setBorrowed(false);
                        book.setDueDate(null); // Clear the due date
                        System.out.println(user.getName() + " returned the book: " + book.getTitle());
                        }
                        else
                        {
                        	System.out.println(user.getName()+" did not borrow this book, so he/she cannot return it!");
                        }
                    } else {
                        System.out.println("Please log in to return books.");
                    }
                } else {
                    System.out.println("Access denied: User does not belong to the same university as this library's faculty.");
                }
            } else {
                System.out.println("Access denied: User does not belong to the same faculty as this library.");
            }
        }

        /**
         * Allows a user to reserve a book in the library.
         * 
         * @param user the user reserving the book
         * @param book the book being reserved
         */
        public void reserveBook(User user, Book book) {
            // Check if user belongs to the same faculty and university
            if (user.getFaculty() != null && user.get_faculty().getName().equals(this.faculty.getName())) {
                if (user.getUniversity() != null && user.getUniversity().equals(this.faculty.getUniversity())) {
                    if (isUserLoggedIn(user)) {
                    	
                    	if(!blockedUsers.contains(user))
                    	{
                        Rules rules = book.getRules(); // Assuming Book has a getRules() method
                        
                        // Check if the user can reserve the book and if the book is not already globally reserved
                        if (rules.canReserve(user, book) && !globallyReservedBooks.containsKey(book)) {
                            boolean isReserved = user.reserveBook(book); // Attempt to reserve the book
                            
                            
                            if (isReserved && !globallyBorrowedBooks.contains(book)) {
                                 // Mark the book as globally reserved
                                globallyReservedBooks.put(book, user); // Add the reservation to the reservedBooks map
                                System.out.println(user.getName() + " successfully reserved the book: " + book.getTitle());
                            } else {
                                System.out.println(user.getName() + " could not reserve the book. Added to waiting list.");
                            }
                        } else {
                            System.out.println("Cannot reserve the book: " + book.getTitle() + ". Rules not satisfied or the book is globally reserved.");
                        }
                    	}
                    	else
                    	{
                    		System.out.println("You are on penalty because you returned a book late. ");
                    	}
                    } else {
                        System.out.println("Please log in to reserve books.");
                    }
                } else {
                    System.out.println("Access denied: User does not belong to the same university as this library's faculty.");
                }
            } else {
                System.out.println("Access denied: User does not belong to the same faculty as this library.");
            }
        }
        /**
         * Gets the user who has reserved a specific book.
         * 
         * @param book the book to check
         * @return the user who reserved the book
         */
        public User getUserWhoReservedBook(Book book) {
            return globallyReservedBooks.get(book);
        }

        /**
         * 
         * @param user
         */
        public void waive(User user)
        {
        	blockedUsers.remove(user);
        	user.setPenalty(0);
        }

        /**
         * Searches for books in the library based on a search query and criterion.
         * 
         * @param query    the search query
         * @param searchBy the search criterion (e.g., title, author, isbn, genre)
         * @return a list of books that match the search criteria
         */
        public List<Book> searchBooks(String query, String searchBy) {
            List<Book> result = new ArrayList<>();
            
            // Loop through each book in the library's collection
            for (Book book : allBooks) { // Assuming library.getBooks() returns a list of books
                switch (searchBy.toLowerCase()) {
                    case "title":
                        if (book.getTitle().toLowerCase().contains(query.toLowerCase())) {
                            result.add(book);
                        }
                        break;
                    case "author":
                        if (book.getAuthor().toLowerCase().contains(query.toLowerCase())) {
                            result.add(book);
                        }
                        break;
                    case "isbn":
                        if (book.getIsbn().toLowerCase().contains(query.toLowerCase())) {
                            result.add(book);
                        }
                        break;
                    case "genre":
                        if (book.getGenre().toLowerCase().contains(query.toLowerCase())) {
                            result.add(book);
                        }
                        break;
                    default:
                        System.out.println("Invalid search criterion.");
                        break;
                }
            }
            
            return result;
        }

        /**
         * Allows a user to borrow a resource from the library.
         * 
         * @param user     the user borrowing the resource
         * @param resource the resource being borrowed
         */
        public void borrowResource(User user, LibraryResource resource) {
            Rules rules = resource.getRules(); // Get the rules for the resource
            
            if(((user instanceof Professor) && ((resource.getRules().get_borrowable_student())==false)))
            {
            	return;
            }
            
            if(((user instanceof Student) && ((resource.getRules().get_borrowable_student())==false)))
            {
            	return;
            }

            
            if (user.isLoggedIn() && user.canBorrowResource(resource) && rules.validateUser(user, resource) && rules.canBeBorrowed(user, resource) && !borrowedResources.contains(resource)
            		 ) {
            	if(ReservedResources.containsKey(resource) )
            	{
            		if(ReservedResources.get(resource).equals(user))

            		{
            		     user.borrowResource(resource);
                         borrowedResources.add(resource);
                         if(resource instanceof Book)
                         {
                        	 globallyBorrowedBooks.add((Book) resource);
                         }
                         System.out.println(user.getName() + " borrowed " + resource.getTitle());
            		}
            	
            	}
            	else
            	{
            		if(!ReservedResources.containsKey(resource))
            		{
            	     user.borrowResource(resource);
                     borrowedResources.add(resource);
                     if(resource instanceof Book)
                     {
                    	 globallyBorrowedBooks.add((Book) resource);
                     }
                     System.out.println(user.getName() + " borrowed " + resource.getTitle());
            	}
            	}
           
            } else {
                System.out.println("Borrowing not allowed for " + user.getName() + " and resource: " + resource.getTitle());
            }
        }


      
        /**
         * Allows a user to return a borrowed resource to the library.
         * 
         * @param user     the user returning the resource
         * @param resource the resource being returned
         */
        public void returnResource(User user, LibraryResource resource) {
            if (user.isLoggedIn()) { // Check if the user is logged in
                if (user.getBorrowedResources().contains(resource)) { // Check if the resource is borrowed by the user
                    user.returnResource(resource); // Call method to handle the return
                    returnedResources.add(resource);
                    borrowedResources.remove(resource);
                    if(resource instanceof Book)
                    {
                    	globallyBorrowedBooks.remove((Book) resource);
                    	 if(!globallyReturnedBooks.contains(resource))
                         {
                         	globallyReturnedBooks.add((Book)resource);
                         }
                    
                    }
                    
                } else {
                    System.out.println("No borrowed resource found for " + user.getName() + " to return: " + resource.getTitle());
                }
            } else {
                System.out.println("Please log in to return resources.");
            }
        }

        /**
         * Allows a user to renew a borrowed resource.
         * 
         * @param user       the user renewing the resource
         * @param resource   the resource being renewed
         * @param renewCount the number of times the resource can be renewed
         */
        public void renewResource(User user, LibraryResource resource, int renewCount) {
        	
        	
        	
        	
            if (user.isLoggedIn()) { // Check if the user is logged in
            	  User reservedBy = ReservedResources.get(resource);
                  boolean isReservedForUser = (reservedBy != null && reservedBy.equals(user));
                if (!user.getBorrowedResources().contains(resource)&&!ReservedResources.containsKey(resource) || isReservedForUser && resource.getRules().canBeRenewed(user, renewCount)) { // Check if the resource is borrowed by the user
                    user.renewResource(resource, renewCount); // Call method to handle the renewal
                    borrowResource(user, resource);
                    //System.out.println(user.getName() + " renewed the resource: " + resource.getTitle());
                } 
                else {
                    System.out.println("Renewal not allowed for the resource: " + resource.getTitle());
                }
            } else {
                System.out.println("Please log in to renew resources.");
            }
        }


        /**
         * Allows a user to reserve a resource from the library.
         * 
         * @param user     the user reserving the resource
         * @param resource the resource being reserved
         */
        public void reserveResource(User user, LibraryResource resource) {
            Rules rules = resource.getRules(); // Get the rules for the resource
            if (user.canReserve() && rules.canReserve(user, resource) && !ReservedResources.containsKey(resource) && !borrowedResources.contains(resource)) {
                user.reserveResource(resource);
               
                ReservedResources.put(resource, user);
                System.out.println(user.getName() + " reserved the resource: " + resource.getTitle());
            } else {
                System.out.println("Reservation not allowed for " + user.getName());
            }
        }


        /**
         * Lists all available resources in the library.
         */
        public void listAvailableResources() {
            System.out.println("Available Resources: ");
            for (LibraryResource resource : availableResources) {
                System.out.println(resource.getTitle());
            }
        }

        /**
         * Lists all borrowed resources in the library.
         */
        public void listBorrowedResources() {
            System.out.println("Borrowed Resources: ");
            for (LibraryResource resource : borrowedResources) {
                System.out.println(resource.getTitle());
            }
        }

        /**
         * Lists all reserved resources in the library.
         */
        public void listReservedResources() {
            System.out.println("Reserved Resources: ");
            for (Entry<LibraryResource, User> entry : ReservedResources.entrySet()) {
                LibraryResource resource = entry.getKey();   // Get the resource (e.g., Book)
                User user = entry.getValue();                 // Get the user who reserved it

                // Print the resource's title and the name of the user who reserved it
                System.out.println("Resource: " + resource.getTitle() + " reserved by " + user.getName());
            }
        }

        /**
         * Gets the list of resources available in the library.
         * 
         * @return the list of resources
         */
        public List<LibraryResource> getResources() {
            return resources;
        }

        /**
         * Gets the name of the library.
         * 
         * @return the library's name
         */
        public String getName() {
            return name;
        }
        
        /**
         * Gets a list of globally borrowed books.
         * 
         * @return a list of globally borrowed books
         */
        public List<Book> getGloballyBorrowedBooks() {
            return globallyBorrowedBooks;
        }

        /**
         * Gets a list of globally returned books.
         * 
         * @return a list of globally returned books
         */
        public List<Book> getGloballyReturnedBooks() {
            return globallyReturnedBooks;
        }
        
        /**
         * Checks if a user is logged in to the library system.
         * 
         * @param user the user to check
         * @return true if the user is logged in, false otherwise
         */
        public boolean isUserLoggedIn(User user) {
            return loggedInUsers.contains(user);
        }
        
        /**
         * 
         * 
         * @param rule
         */
        // Add rules for specific resource types
        public void setLibraryRules(Rules rule) {
            rules.add(rule);
        }
    

}
