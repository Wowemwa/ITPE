import java.io.Serializable;

/**
 * Requirement 2: Abstract class with fields and methods.
 * Requirement 5: Implements Serializable for file I/O.
 */
public abstract class Member implements Serializable {
    // Attributes (Requirement 2: at least 3)
    private final String memberId;
    private String name;
    private String joinDate; // e.g., "2024-01-15"

    public Member(String memberId, String name, String joinDate) {
        this.memberId = memberId;
        this.name = name;
        this.joinDate = joinDate;
    }

    /**
     * Abstract method to display unique details for each member type.
     */
    public abstract void displayDetails();

    /**
     * Utility method to update common member fields.
     */
    public void updateDetails(String newName) {
        this.name = newName;
        System.out.println("Member ID " + memberId + " name updated to: " + newName);
    }

    // Getters (Essential for CRUD and factory)
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getMemberType() {
        return this.getClass().getSimpleName();
    }
}