import java.util.ArrayList;
import java.util.List;

/**
 * Represents a university with a name, faculties, and a list of users (such as students, professors, etc.).
 * The University class allows adding users and faculties, as well as retrieving them.
 */

public class University {
    private String name;
    private List<Faculty> faculties;
    private List<User> users;
    
    
    /**
     * Constructs a University object with the specified name.
     *
     * @param name the name of the university
     */
    
    public University(String name) {
        this.name = name;
        this.faculties = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    
    /**
     * Adds a user to the university's user list.
     *
     * @param user the user to be added (could be a student, professor, etc.)
     */
    public void addUser(User user) {
        users.add(user);
    }
    
    /**
     * Adds a faculty to the university's list of faculties.
     *
     * @param faculty the faculty to be added
     */
    
    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }


    /**
     * Returns the list of faculties in the university.
     *
     * @return the list of faculties
     */
    public List<Faculty> getFaculties() {
        return faculties;
    }

    /**
     * Returns the name of the university.
     *
     * @return the name of the university
     */
    public String getName() {
        return name;
    }
}
