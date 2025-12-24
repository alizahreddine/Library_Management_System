import java.util.ArrayList;
import java.util.List;

/**
 * Represents a faculty within a university, which includes a list of libraries and users.
 * Each faculty can have its own set of rules applied to the library resources.
 */
public class Faculty {
    private String name;
    private University university;
    private List<Library> libraries;
    private List<User> users;
    private Rules rules; // Common rules for all resources in the faculty

    /**
     * Constructs a new Faculty instance with the specified name and associated university.
     *
     * @param name      the name of the faculty
     * @param university the university to which the faculty belongs
     */
    public Faculty(String name, University university) {
        this.name = name;
        this.libraries = new ArrayList<>();
        this.users = new ArrayList<>();
  
        this.university = university;
    }

    /**
     * Adds a library to the faculty's list of libraries.
     *
     * @param library the {@link Library} to be added
     */
    public void addLibrary(Library library) {
        libraries.add(library);
    }
    
    /**
     * Adds a user to the faculty's list of users.
     *
     * @param user the {@link User} to be added
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Retrieves the list of libraries in the faculty.
     *
     * @return a list of {@link Library} objects
     */
    public List<Library> getLibraries() {
        return libraries;
    }

    
    /**
     * Retrieves the university associated with the faculty.
     *
     * @return the {@link University} of the faculty
     */
    public University getUniversity() {
        return university;
    }
    
    /**
     * Retrieves the common rules applied to all resources in the faculty.
     *
     * @return the {@link Rules} object representing the rules
     */
    public Rules getRules() {
        return rules;
    }

    /**
     * Retrieves the name of the faculty.
     *
     * @return the name of the faculty
     */
    public String getName() {
        return name;
    }
    
    
    /**
     * Checks whether this faculty is equal to another object.
     * Two faculties are considered equal if their names are the same.
     *
     * @param obj the object to compare this faculty to
     * @return {@code true} if the faculties are the same, {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Faculty faculty = (Faculty) obj;
        return name != null && name.equals(faculty.name);
    }
    
    /**
     * Generates a hash code for the faculty based on its name.
     *
     * @return the hash code for this faculty
     */
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
}
