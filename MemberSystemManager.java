import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Requirement 4: Applies Singleton design pattern (Additional applicable design pattern).
 * Requirement 4: Implements Iterable for Iterator design pattern.
 * Requirement 5: Includes methods to read/write file contents.
 * Requirement 6: Includes methods for insertion, searching, deletion, and updating operations.
 */
public class MemberSystemManager implements Iterable<Member>, Serializable {
    private static MemberSystemManager instance;
    private List<Member> members;
    private static final String FILE_NAME = "members.dat";

    // --- Singleton Pattern Implementation ---
    private MemberSystemManager() {
        this.members = new ArrayList<>();
        loadMembers(); // Attempt to load data on initialization
    }

    /**
     * Returns the single instance of the MemberSystemManager.
     * @return The singleton instance.
     */
    public static MemberSystemManager getInstance() {
        if (instance == null) {
            instance = new MemberSystemManager();
        }
        return instance;
    }

    /**
     * Resets the singleton instance (for testing/demo purposes only).
     */
    public static void resetInstance() {
        instance = null;
    }

    // --- File I/O (Persistence) Implementation (Requirement 5) ---

    /**
     * Reads file contents to instantiate objects (loads members from disk).
     */
    @SuppressWarnings("unchecked")
    public void loadMembers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            this.members = (List<Member>) ois.readObject();
            System.out.println("System: Successfully loaded " + members.size() + " members from file.");
        } catch (FileNotFoundException e) {
            System.out.println("System: No member file found. Starting with an empty list.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("System Error loading members: " + e.getMessage());
            this.members = new ArrayList<>(); // Initialize empty list on error
        }
    }

    /**
     * Writes updated data to a file (saves members to disk).
     */
    public void saveMembers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(members);
            System.out.println("System: Successfully saved " + members.size() + " members to file.");
        } catch (IOException e) {
            System.err.println("System Error saving members: " + e.getMessage());
        }
    }

    // --- CRUD Operations (Requirement 6) ---

    /**
     * Insertion operation (Add a member).
     * @param member The Member object to add.
     */
    public void insertMember(Member member) {
        members.add(member);
        System.out.println("CRUD: Inserted " + member.getName() + " (" + member.getMemberType() + ").");
        saveMembers();
    }

    /**
     * Searching operation (Find a member by ID).
     * @param memberId The ID of the member to find.
     * @return The found Member object, or null if not found.
     */
    public Member searchMember(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                System.out.println("CRUD: Found member ID " + memberId + ".");
                return m;
            }
        }
        System.out.println("CRUD: Member ID " + memberId + " not found.");
        return null;
    }

    /**
     * Deletion operation (Remove a member by ID).
     * @param memberId The ID of the member to remove.
     * @return True if deleted, false otherwise.
     */
    public boolean deleteMember(String memberId) {
        Member member = searchMember(memberId);
        if (member != null) {
            members.remove(member);
            System.out.println("CRUD: Deleted member ID " + memberId + " (" + member.getName() + ").");
            saveMembers();
            return true;
        }
        return false;
    }

    /**
     * Updating operation (Updates a member's name by ID).
     * Note: More complex updates (like changing specific subclass fields) should be handled by calling the specific update methods on the returned Member object.
     * @param memberId The ID of the member to update.
     * @param newName The new name.
     */
    public void updateMember(String memberId, String newName) {
        Member member = searchMember(memberId);
        if (member != null) {
            member.updateDetails(newName);
            System.out.println("CRUD: Updated member ID " + memberId + " name to " + newName + ".");
            saveMembers();
        }
    }

    /**
     * Helper to list all members.
     */
    public void listAllMembers() {
        System.out.println("\n--- All Current Members (" + members.size() + ") ---");
        if (members.isEmpty()) {
            System.out.println("The member list is empty.");
        } else {
            for (Member member : members) {
                member.displayDetails();
            }
        }
        System.out.println("--------------------------------\n");
    }

    // --- Iterator Pattern (Requirement 4) ---

    @Override
    public Iterator<Member> iterator() {
        return new MemberIterator(members);
    }
}