import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // Create Library
    	System.out.println("will create university, faculties, libraries, admins, ");
    	University AUB = new University("AUB");
    	///•	Create three faculties and assign to each faculty three libraries
    	Faculty MSFEA = new Faculty("MSFEA", AUB);
    	Faculty FHS = new Faculty("FHS", AUB);
    	Faculty FAS = new Faculty("FHS", AUB);
    	Library library1_MSFEA = new Library("AUB Library", MSFEA);
    	Library library2_MSFEA = new Library("AUB Library", MSFEA);
    	Library library3_MSFEA = new Library("AUB Library", MSFEA);
    	Library library1_FHS = new Library("AUB Library", FHS);
    	Library library2_FHS = new Library("AUB Library", FHS);
    	Library library3_FHS = new Library("AUB Library", FHS);
    	Library library1_FAS = new Library("AUB Library", FAS);
    	Library library2_FAS = new Library("AUB Library", FAS);
    	Library library3_FAS = new Library("AUB Library", FAS);
    	
    	///•	Create an Admin for each library
    	AdminAccount admin = new AdminAccount("Ali", "john.doe@aub.edu.lb", library1_MSFEA, MSFEA);
    	AdminAccount admin1 = new AdminAccount("JOE", "joe@aub.edu.lb", library2_MSFEA, MSFEA);
    	AdminAccount admin2 = new AdminAccount("Khaled", "khaled@aub.edu.lb", library3_MSFEA, MSFEA);
    	AdminAccount admin3 = new AdminAccount("Mariam", "mariam@aub.edu.lb", library1_FHS, FHS);
    	AdminAccount admin4 = new AdminAccount("Sara", "sara@aub.edu.lb", library2_FHS, FHS);
    	AdminAccount admin5 = new AdminAccount("Ahmad", "ahmad@aub.edu.lb", library3_FHS, FHS);
    	AdminAccount admin6 = new AdminAccount("Salem", "salem@aub.edu.lb", library1_FAS, FAS);
    	AdminAccount admin7 = new AdminAccount("Person", "person@aub.edu.lb", library2_FAS, FAS);
    	AdminAccount admin8 = new AdminAccount("Hi", "hi@aub.edu.lb", library3_FAS, FAS);
    	
        // Create Time Slots for admin
        TimeSlot timeSlot1 = new TimeSlot("Monday", LocalTime.of(9, 0), LocalTime.of(11, 0));
        TimeSlot timeSlot2 = new TimeSlot("Wednesday", LocalTime.of(14, 0), LocalTime.of(16, 0));
        // Admin adds time slots to schedule
        admin.addTimeSlot(timeSlot1);
        admin.addTimeSlot(timeSlot2);	

    	System.out.println("done creating university, faculties, libraries.");
        //Testing admin functionalities:
        // Admin adds books to library

    	System.out.println("");
        System.out.println("will define resources rules, assign them to libraries, define a student and a professor, log them in, populate libraries with resources. ");
     
        // Create a LoginService instance
        LoginService loginService = new LoginService(library1_MSFEA);
      
        //Rules rules = new BookRules();  // Assuming you have a valid Rules object.
        LocalDateTime dueDate = LocalDateTime.now().plusDays(14);  // Example due date
        
        /*
         * •	Let the Admins configure rules and assign them to each resources as follows:
•	A physical book can only be borrowed for 3 days by a student with no renewal option. 
•	Whereas it can be borrowed for one week by a professor with the option to renew only once. 
•	A conference room can be reserved by professors or students only; a maximum duration of a reservation is 1 hour. 
•	An electronic resource can be used only by students for a duration of 1 hour not renewable during a specific period of the day. 

         */
        eBookRules eBookRules = admin.createEBookRules("Usage of eBooks is limited to 1 hour.", 1, true, true, false, true, true); //eBook is not borrowable
        PhysicalBookRules PhysicalBookRules = admin.createPhysicalBookRules("Usage of Physical Books is limited to 1 week.", true, true, true, 3, 7, true,true); //168 hours is 1 week
        TabletRules tabletRules = admin.createTabletRules("Usage of tablets is limited to 1 hours.", 1, true, true, true, true,false, true,true);
        PCRules PCRules = admin.createPCRules("PC usage is limited to 1 hours.", 1, false, true, true, true, false, true, true);
        MeetingRoomRules meetingRoomRules = admin.createMeetingRoomRules("Meeting rooms can be booked for a maximum of 1 hours.", 1, false, true, true, false, true);
        
        
    	/*
    	 * •	Let the admin populate libraries with resources. For each library assign:
•	Two books
•	Two electronic resources
•	Two meeting rooms
•	Create one Professor and one students per faculty
    	 */
        eBook ebook = new eBook("Java Programming", "A book on Java", "John Doe", "1234567890", "PDF", LocalDateTime.now().plusDays(7), library1_MSFEA, 2023, eBookRules, "Action");
        PhysicalBook physicalBook = new PhysicalBook("Learn Algorithms", "A book on algorithms", "Jane Smith", "123456789", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2020, PhysicalBookRules,"Romance");
        PC pc1 = new PC("Dell", "Room 101", "PC1", true, PCRules, dueDate);
        Tablet tablet1 = new Tablet("Samsung", "Shelf 1", "Tablet1", true, tabletRules, dueDate);
        MeetingRoom meetingRoom1 = new MeetingRoom("Meeting Room A", "BDH", true,"81050282", meetingRoomRules);
        MeetingRoom meetingRoom2 = new MeetingRoom("Meeting Room B", "ELH", true,"03030303", meetingRoomRules);
        
        // Admin assigns rules to resources
        admin.assignRulesToResource(pc1,PCRules);
        admin.assignRulesToResource(tablet1, tabletRules);
        admin.assignRulesToResource(meetingRoom1, meetingRoomRules);
        admin.assignRulesToResource(meetingRoom2, meetingRoomRules);
        
       
        Student student = new Student("Alice", "123 Street", "123-456-7890", "alice@email.com", MSFEA, "S123", 0, "password123", AUB);
        Professor professor = new Professor("Dr. Bob", "456 Avenue", "987-654-3210", "bob@email.com", MSFEA, "P456", 0, "password456", "Professor", AUB);
        Student student_FAS = new Student("Alice", "123 Street", "123-456-7890", "alice@email.com", FAS, "S123", 0, "password123", AUB);
        Professor professor_FAS = new Professor("Dr. Bob", "456 Avenue", "987-654-3210", "bob@email.com", FAS, "P456", 0, "password456", "Professor", AUB);
        Student student_FHS = new Student("Alice", "123 Street", "123-456-7890", "alice@email.com", FHS, "S123", 0, "password123", AUB);
        Professor professor_FHS = new Professor("Dr. Bob", "456 Avenue", "987-654-3210", "bob@email.com", FHS, "P456", 0, "password456", "Professor", AUB);
          
        // Admin adds users
        admin.addUser(student);
        admin.addUser(professor);
              
        admin.addPCToLibrary(pc1, library1_MSFEA);
        admin.addTabletToLibrary(tablet1, library1_MSFEA);
        admin.addMeetingRoomToLibrary(meetingRoom1, library1_MSFEA);
        admin.addMeetingRoomToLibrary(meetingRoom2, library1_MSFEA);
        admin.addBook(ebook);
        admin.addBook(physicalBook);
       
        admin1.addPCToLibrary(pc1, library2_MSFEA);
        admin1.addTabletToLibrary(tablet1, library2_MSFEA);
        admin1.addMeetingRoomToLibrary(meetingRoom1, library2_MSFEA);
        admin1.addMeetingRoomToLibrary(meetingRoom2, library2_MSFEA);
        admin1.addBook(ebook);
        admin1.addBook(physicalBook);
        
        admin2.addPCToLibrary(pc1, library3_MSFEA);
        admin2.addTabletToLibrary(tablet1, library3_MSFEA);
        admin2.addMeetingRoomToLibrary(meetingRoom1, library3_MSFEA);
        admin2.addMeetingRoomToLibrary(meetingRoom2, library3_MSFEA);
        admin2.addBook(ebook);
        admin2.addBook(physicalBook);
        
        admin3.addPCToLibrary(pc1, library1_FHS);
        admin3.addTabletToLibrary(tablet1, library1_FHS);
        admin3.addMeetingRoomToLibrary(meetingRoom1, library1_FHS);
        admin3.addMeetingRoomToLibrary(meetingRoom2, library1_FHS);
        admin3.addBook(ebook);
        admin3.addBook(physicalBook);
        
        admin4.addPCToLibrary(pc1, library2_FHS);
        admin4.addTabletToLibrary(tablet1, library2_FHS);
        admin4.addMeetingRoomToLibrary(meetingRoom1, library2_FHS);
        admin4.addMeetingRoomToLibrary(meetingRoom2, library2_FHS);
        admin4.addBook(ebook);
        admin4.addBook(physicalBook);
        
        admin5.addPCToLibrary(pc1, library3_FHS);
        admin5.addTabletToLibrary(tablet1, library3_FHS);
        admin5.addMeetingRoomToLibrary(meetingRoom1, library3_FHS);
        admin5.addMeetingRoomToLibrary(meetingRoom2, library3_FHS);
        admin5.addBook(ebook);
        admin5.addBook(physicalBook);
        
        admin6.addPCToLibrary(pc1, library1_FAS);
        admin6.addTabletToLibrary(tablet1, library1_FAS);
        admin6.addMeetingRoomToLibrary(meetingRoom1, library1_FAS);
        admin6.addMeetingRoomToLibrary(meetingRoom2, library1_FAS);
        admin6.addBook(ebook);
        admin6.addBook(physicalBook);
        
        admin7.addPCToLibrary(pc1, library2_FAS);
        admin7.addTabletToLibrary(tablet1, library2_FAS);
        admin7.addMeetingRoomToLibrary(meetingRoom1, library2_FAS);
        admin7.addMeetingRoomToLibrary(meetingRoom2, library2_FAS);
        admin7.addBook(ebook);
        admin7.addBook(physicalBook);
        
        admin8.addPCToLibrary(pc1, library3_FAS);
        admin8.addTabletToLibrary(tablet1, library3_FAS);
        admin8.addMeetingRoomToLibrary(meetingRoom1, library3_FAS);
        admin8.addMeetingRoomToLibrary(meetingRoom2, library3_FAS);
        admin8.addBook(ebook);
        admin8.addBook(physicalBook);
        System.out.println("finished defining resources rules, assign them to libraries, define a student and a professor, log them in, populate libraries with resources.\n");

    
        
        /*•	A physical book can only be borrowed for 3 days by a student with no renewal option. 
•	Whereas it can be borrowed for one week by a professor with the option to renew only once
*/
        System.out.println("will show some rules of physical books as in problem statement:");
        System.out.println("a professor can access a book for: "+PhysicalBookRules.getMaxDuration(professor)+ " days");
        System.out.println("a student can access a book for: "+PhysicalBookRules.getMaxDuration(student)+ " days");
        System.out.println("Is a book renewable by a professor for one borrowing period? "+ PhysicalBookRules.canBeRenewed(professor, 1));
        System.out.println("Is a book renewable by a professor for two borrowing periods? "+ PhysicalBookRules.canBeRenewed(professor, 2));
        System.out.println("Is a book renewable by a student for one borrowing period? "+ PhysicalBookRules.canBeRenewed(student,1));
        System.out.println("done showing some rules of physical books as in problem statement:");
        /*•	An electronic resource can be used only by students for a duration of 1 hour not renewable during a specific period of the day
         * 
         */

        System.out.println("will show some rules of electronic resources as in problem statement:");
        System.out.println("Can a professor access a tablet? " +tabletRules.isRenewable(professor));
        System.out.println("Can a student access a tablet? "+tabletRules.isRenewable(student)+ " ,for how long? "+ tabletRules.getMaxDuration() +" hour");
        System.out.println("Can a professor access a PC? " +PCRules.isRenewable(professor));
        System.out.println("Can a student access a PC? "+PCRules.isRenewable(student)+" ,for how long? "+ tabletRules.getMaxDuration()+" hour");
        System.out.println("done showing some rules of electronic resources as in problem statement:");
        System.out.println("");
        
        /*
         * •	A conference room can be reserved by professors or students only; a maximum duration of a reservation is 1 hour. 
         */
        
        System.out.println("will show some rules of conference rooms as in problem statement:");
        System.out.println("Can both professors and students access a conference room? "+meetingRoomRules.isAvailableForAllUsers());
        System.out.println("What is the duration of reserving a meeting room? "+meetingRoomRules.getMaxDuration()+" hour");
        System.out.println("done showing some rules of conference rooms as in problem statement:");
        System.out.println("");
        
        

      
        //Admin functionalities
        System.out.println("");
        System.out.println(" Will show Some functionalities of admin: ");
        System.out.println("");
        System.out.println(" admin can view books: ");
        System.out.println("");
        admin.viewAllBooks();
        System.out.println(" admin can delete, and update books: ");
        admin.deleteBook(ebook.getIsbn());
        admin.updateBook(physicalBook.getIsbn(), "Updated book", "Changed the description");
        admin.viewAllBooks();
        System.out.println("");
        // Admin views all users
        System.out.println(" admin can view users: ");
        admin.viewAllUsers();
        System.out.println("");
	    // Admin views popular books
        System.out.println(" admin can view popular books: ");
	    admin.viewPopularBooks(); 
	    System.out.println("");
	    // Admin views frequent users
	    System.out.println(" admin can view frequent users: ");
	    admin.viewFrequentUsers(); 
	    System.out.println("");
	    // Admin views overdue books
	    System.out.println(" admin can view overdue books: ");
	    admin.viewOverdueBooks(); 
	    System.out.println("");
	    
        admin.viewAllBooks();
        System.out.println("");
        // Admin views borrow/return logs
        System.out.println(" admin can view borrow/return logs:");
        admin.viewBorrowReturnLogs();
        System.out.println("");

        // Admin views schedule
        System.out.println("can view admin's schedule.");
        admin.viewSchedule();   
        System.out.println("");
        System.out.println(" finished testing admin functionalities ");
        System.out.println("");
       
        //Book functions:
        System.out.println("will test book functionalities: ");
        System.out.println("can see book details of any book");
        ebook.showBookDetails();
        
        // User Login Simulation
        System.out.println("\n-- User Login Simulation --");
        loginService.addUser(student);  // Register user1
        loginService.addUser(professor);  // Register user2
        System.out.println("show all library resources");
        System.out.println(library1_MSFEA.getResources());
        System.out.println("Before logging "+student.getName()+" in: ");
        library1_MSFEA.borrowResource(student, physicalBook);
        // Attempt to log in
        User loggedInUser = loginService.authenticate(student);
        if (loggedInUser != null) {
            System.out.println("Login successful for: " + loggedInUser.getName());
        }
       
        
        System.out.println("After logging "+student.getName()+" in: ");
        library1_MSFEA.borrowResource(student, physicalBook);
        System.out.println("A book is already borrowed: ");
        library1_MSFEA.borrowResource(loggedInUser, physicalBook);
        library1_MSFEA.borrowResource(professor, physicalBook);
        
        
        //Creating students and professors and authentication:
        Student student1 = new Student("Ali", "123 Street", "123-456-7891230", "ali@email.com", MSFEA, "S123", 0, "password123", AUB);
        Student student2 = new Student("Karim", "123 Street", "123-456-7890", "karim@email.com", FHS, "S123", 0, "password123", AUB);
        Professor professor1 = new Professor("Nour", "456 Avenue", "987-654-3210", "nour@email.com", FAS, "P45", 0, "password456", "Professor", AUB);
        Professor professor2 = new Professor("Mariam", "456 Avenue", "987-654-3210", "mariam@email.com",MSFEA, "P6", 0, "password456", "Professor", AUB);
        
        loginService.addUser(student1);
        loginService.addUser(student2);
        loginService.addUser(professor1);
        loginService.addUser(professor2);
        
        
        User loggedInUser1 = loginService.authenticate(student1);
        User loggedInUser2 = loginService.authenticate(student2);
        User loggedInUser3 = loginService.authenticate(professor1);
        User loggedInUser4 = loginService.authenticate(professor2);
        
        admin.addUser(loggedInUser1);
        admin.addUser(loggedInUser2);
        admin.addUser(loggedInUser3);
        admin.addUser(loggedInUser4);
        System.out.println("\n-- done from User Login Simulation --");
        
        //create many books
        System.out.println("Let's add some books to test more");
        PhysicalBook physicalBook1 = new PhysicalBook("First", "A book on algorithms", "Jane Smith", "1", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2001, PhysicalBookRules,"Romance");
        PhysicalBook physicalBook2 = new PhysicalBook("Second", "A book on algorithms", "Jane Smith", "12", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2002, PhysicalBookRules,"Action");
        PhysicalBook physicalBook3 = new PhysicalBook("Third", "A book on algorithms", "Harper Lee", "123", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2003, PhysicalBookRules,"SciFi");
        PhysicalBook physicalBook4 = new PhysicalBook("Fourth", "A book on algorithms", "Harper Lee", "1234", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2004, PhysicalBookRules,"Realistic");
        PhysicalBook physicalBook5 = new PhysicalBook("Fifth", "A book on algorithms", "Jane Smith", "12345", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2005, PhysicalBookRules,"Scientific");
        PhysicalBook physicalBook6 = new PhysicalBook("Sixth", "A book on algorithms", "Jane Smith", "123456", "Shelf A1", LocalDateTime.now().plusDays(14), library1_MSFEA, 2006, PhysicalBookRules,"Documentary");
        
        admin.addBook(physicalBook1);
        admin.addBook(physicalBook2);
        admin.addBook(physicalBook3);
        admin.addBook(physicalBook4);
        admin.addBook(physicalBook5);
        admin.addBook(physicalBook6);
        

        //show me all resources of this library.
        /*
         * 
         * •	Simulate the activity of the personas to show the features of your code as follows:
•	Student and professor search for a book
•	Student and professor borrow a book, reserve a book if it is already borrowed
•	Book a conference room
•	Use an electronic device
•	Show how the rules were applied on the above.

         */
        System.out.println("\n-- SHOW LIBRARY RESOURCES --");
        library1_MSFEA.displayLibraryResources();
        
        
        //Student and professor search for a book
        System.out.println("\n-- SHOW ME THAT STUDENTS AND PROFESSORS CAN SEARCH FOR BOOKS BASED ON A CERTAIN CRITERIA. --");
        List<Book> searchResult = library1_MSFEA.searchBooks("First", "title");
        System.out.println("Search results by title:");
        for (Book book : searchResult) {
            System.out.println(book);
        }
        
        searchResult = library1_MSFEA.searchBooks("Harper Lee", "author");
        System.out.println("\n Search results by author:");
        for (Book book : searchResult) {
            System.out.println(book);
        }
        
        //•	Student and professor borrow a book, reserve a book if it is already borrowed
        /*
         * note that user1 is a student
         * user 4 is a professor
         * •	A late penalty can be applied to prevent a user from borrowing a book for a specific period of time if he/she returned a book late
         */
        System.out.println("\n BORROW A BOOK:");
        library1_MSFEA.borrowBook(loggedInUser1, physicalBook1); //borrow a book
        System.out.println("\n cannot borrow book that is already borrowed:");
        library1_MSFEA.borrowBook(loggedInUser4, physicalBook1); //cannot borrow book that is already borrowed
        System.out.println("\n didn't return a book late!");
        
        System.out.println("Reserve a book which is already Borrowed");
        library1_MSFEA.reserveBook(loggedInUser4, physicalBook1);
        
        
        library1_MSFEA.returnBook(loggedInUser1, physicalBook1, false); //didn't return a book late!
        System.out.println("next function");
        library1_MSFEA.borrowBook(loggedInUser4, physicalBook1); //a professor can borrow that book!
        System.out.println("next function");
        library1_MSFEA.returnBook(loggedInUser4, physicalBook1, false);//the professor didn't return the book late!
        System.out.println("next function");
        //library1_MSFEA.reserveBook(loggedInUser4, physicalBook1);//professor reserves.
        System.out.println("next function");
        library1_MSFEA.borrowBook(loggedInUser1, physicalBook1);//student cannot borrow the book since he's not the one who reserved.
        System.out.println("next function");
        library1_MSFEA.borrowBook(loggedInUser4, physicalBook1); // professor borrows the book reserved for them.
        System.out.println("next function");
        library1_MSFEA.returnBook(loggedInUser4, physicalBook1, true); //professor mariam returned a book late 
        System.out.println("next function");
        System.out.println("mariam should not be able to borrow next line: ");
        library1_MSFEA.borrowBook(loggedInUser4, physicalBook1); //cannot borrow since on penalty
        System.out.println("next function");
        library1_MSFEA.borrowBook(loggedInUser1, physicalBook1); //can borrow
        System.out.println("next function");
        library1_MSFEA.returnBook(loggedInUser1, physicalBook1, false); //can borrow
        System.out.println("next function");
        
        System.out.println("will waive the penalty on mariam, now she can borrow and reserve books. ");
        library1_MSFEA.waive(loggedInUser4); //remove penalty which was on mariam
      /*  System.out.println("test reserve a book by ali:");
       // library1_MSFEA.waive(loggedInUser1); //remove penalty

        library1_MSFEA.reserveBook(loggedInUser1, physicalBook1); //can reserve*/
        System.out.println("borrow a book by mariam");
        library1_MSFEA.reserveBook(loggedInUser4, physicalBook1);
        library1_MSFEA.borrowBook(loggedInUser4, physicalBook1); //cannot borrow a book which is reserved

 
        //use an electronic device
        System.out.println(" ");
        System.out.println("Now let's test the PC's and rules on them.");
        PCRules.printPCRules(PCRules);
        library1_MSFEA.borrowResource(loggedInUser4, pc1); //can borrow normally by mariam
        
        library1_MSFEA.borrowResource(loggedInUser1, pc1); //cannot borrow because borrowed by mariam
        System.out.println("next function");
        library1_MSFEA.returnResource(loggedInUser4, pc1); //mariam returns the pc
        System.out.println("next function");
        library1_MSFEA.reserveResource(loggedInUser1, pc1); //student ali reserves the pc
        System.out.println("next function");
        library1_MSFEA.borrowResource(loggedInUser4, pc1); //mariam cannot borrow since reserevd by ali
        System.out.println("next function");
        library1_MSFEA.borrowResource(loggedInUser1, pc1); //ali can borrow since reserved for him
        System.out.println("next function");
        library1_MSFEA.renewResource(loggedInUser1, pc1,1); //ali cannot renew since a pc is not renewable
        System.out.println("next function");
        library1_MSFEA.returnResource(loggedInUser1, pc1); //ali returns the pc
        System.out.println("next function/n");
        System.out.println("Now moving to Tablet rules:");
        tabletRules.printTabletRules(tabletRules);
        library1_MSFEA.borrowResource(loggedInUser1, tablet1); //ali borrows a tablet
        System.out.println("next function");
        library1_MSFEA.renewResource(loggedInUser1, tablet1,1);//ali cannot renew a table because a tablet is not renewable
       
        //book a conference room
        System.out.println("Now moving to meeting rooms:");
        meetingRoomRules.printMeetingRoomRules(meetingRoomRules);
        library1_MSFEA.borrowResource(loggedInUser1, meetingRoom1);
        library1_MSFEA.borrowResource(loggedInUser4, meetingRoom1);
  
        
       /* 
        System.out.println("Testing");
        library1_MSFEA.borrowResource(loggedInUser1, physicalBook1);
        library1_MSFEA.borrowResource(loggedInUser2, physicalBook2);
        library1_MSFEA.borrowResource(loggedInUser3, physicalBook3);
        library1_MSFEA.borrowResource(loggedInUser4, physicalBook4);
        library1_MSFEA.returnResource(loggedInUser1, physicalBook1);
        */
     
        System.out.println("More functions" );
        System.out.println(loggedInUser2.getBorrowedResources());
        System.out.println( loggedInUser2.getReturnHistory());
        
       
        System.out.println("All borrowed books: ");
        for (Book book : library1_MSFEA.getGloballyBorrowedBooks()) {
            System.out.println(book); // Assuming `Book` has a `getTitle()` method
        }
        
        System.out.println("All returned books: ");
        for (Book book : library1_MSFEA.getGloballyReturnedBooks()) {
            System.out.println(book); // Assuming `Book` has a `getTitle()` method
        }
        
        // Log out the user
        loginService.logout(loggedInUser1);
        library1_MSFEA.borrowResource(student, ebook); //outputs 0 since an eBook is not borrowable.
        library1_MSFEA.borrowResource(student, meetingRoom1); //doesn't work since not logged in.
       
        
        System.out.println("Logged out: " + loggedInUser1.getName());
        
        System.out.println("");
        // Test if rules are being assigned well:
        System.out.println("Testing rules:");
        
        eBookRules.printeBookRules(eBookRules);
        PhysicalBookRules.printPhysicalBookRules(PhysicalBookRules, loggedInUser1);
        PCRules.printPCRules(PCRules);
        tabletRules.printTabletRules(tabletRules);
        meetingRoomRules.printMeetingRoomRules(meetingRoomRules);
        System.out.println("");
        System.out.println("\nTesting functionality of eBook Rules:");
        ((PCRules) pc1.getRules()).printPCRules((PCRules)pc1.getRules());
        
        System.out.println("Can the student borrow the eBook? " + student.canBorrowBook(ebook));
        System.out.println("Can the professor borrow the eBook? " + professor.canBorrowBook(ebook));

        System.out.println("\nTesting Physical Book Rules:");
        System.out.println("Can the student borrow the physical book? " + student.canBorrowBook(physicalBook));
        System.out.println("Can the professor borrow the physical book? " + professor.canBorrowBook(physicalBook));

        System.out.println("\nTesting Tablet Rules:");
        System.out.println("Can the student use the tablet? " + tabletRules.isAvailableForAllUsers());
        System.out.println("Max usage duration for the tablet: " + tabletRules.getMaxDuration() + " hours");
    
        
        
        // Test canBeReserved() for both eBook and PhysicalBook
        System.out.println("Can the eBook be reserved? " + ebook.canBeReserved(student)); // Should print false
        System.out.println("Can the PhysicalBook be reserved? " + physicalBook.canBeReserved(student)); // Should print true if available

        // Test canBeRenewed() for both eBook and PhysicalBook
        System.out.println("Can the eBook be renewed? " + ebook.canBeRenewed(student)); // Should print false
        System.out.println("Can the PhysicalBook be renewed by a professor? " + physicalBook.canBeRenewed(professor)); // Should print true if professor
        System.out.println("Can the PhysicalBook be renewed by a professor? " + physicalBook.canBeRenewed(professor)); // Should print false for regular user, true for a professor
        System.out.println("Can the PhysicalBook be renewed by a student? " + physicalBook.canBeRenewed(student)); //NO! false
        System.out.println("");
        
        
        
    }
}

