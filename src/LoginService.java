import java.util.List;
import java.util.ArrayList;

/**
 * The LoginService class manages user authentication for the library system. 
 * It handles the process of logging in and out users, as well as maintaining a list of registered users.
 */
public class LoginService {
    private List<User> users = new ArrayList<>();  // List of registered users
    private Library library;  // Reference to the Library to update the logged-in list

    /**
     * Constructs a LoginService with a reference to the Library instance.
     * 
     * @param library the Library instance to manage the logged-in users
     */
    public LoginService(Library library) {
        this.library = library;
    }

    /**
     * Authenticates a user by checking their login credentials.
     * If the login is successful, the user is added to the logged-in list in the Library.
     * 
     * @param user the user attempting to log in
     * @return the authenticated user if login is successful, or null if login fails
     */
    public User authenticate(User user) {
        
            if (user.login(user.getEmail(), user.getPassword())) {
                System.out.println("Login successful for: " + user.getName());
                library.logInUser(user);  // Add user to the logged-in list
                return user;
            
        }
        System.out.println("Invalid login credentials.");
        return null;
    }

    /**
     * Logs out a user by removing them from the logged-in list in the Library.
     * 
     * @param user the user to be logged out
     */
    public void logout(User user) {
        library.logOutUser(user);  // Remove user from the logged-in list
    }

    /**
     * Adds a user to the list of registered users.
     * 
     * @param user the user to be added to the list of registered users
     */
    public void addUser(User user) {
        users.add(user);
    }
}
