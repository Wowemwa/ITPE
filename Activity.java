import java.io.Serializable;

/**
 * Requirement 3: Create an interface for each group (Activity).
 * The Activity interface defines the contract for any event or interaction within the Codebyters system.
 */
public interface Activity extends Serializable {
    /**
     * Schedules the activity and prints a confirmation.
     */
    void schedule();

    /**
     * Provides a brief description of the activity.
     * @return A description string.
     */
    String describe();
}