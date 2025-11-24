import java.util.Iterator;

/**
 * Requirement 7: Create Main class to demonstrate your works.
 * Demonstrates Singleton, Factory, Iterator, CRUD, and I/O.
 */
public class Main {
    public static void main(String[] args) {
        // --- 1. Singleton Demonstration and Initial Load (Requirement 4/5) ---
        System.out.println("--- 1. INITIAL SYSTEM SETUP (Singleton & Load) ---");
        MemberSystemManager manager1 = MemberSystemManager.getInstance();
        MemberSystemManager manager2 = MemberSystemManager.getInstance();

        // Should be true, demonstrating a single instance (Singleton)
        System.out.println("Are manager1 and manager2 the same instance? " + (manager1 == manager2));

        // Clear previous state for a fresh demonstration if necessary, otherwise continue with loaded data.
        // manager1.members.clear(); 
        
        manager1.listAllMembers();

        // Setup Factory
        MemberFactory factory = new MemberFactory();

        // --- 2. Factory and Insertion (CRUD - Create) Demonstration (Req 4/6) ---
        System.out.println("--- 2. FACTORY & INSERTION (CREATE) ---");
        
        // Create a Student (ID: CB001)
        Member student = factory.createMember("STUDENT", "Alex Johnson", "2024-08-01", "S1001", "Computer Science", 2026);
        manager1.insertMember(student);

        // Create an Alumnus (ID: CB002)
        Member alumnus = factory.createMember("ALUMNUS", "Ben Carter", "2020-05-15", 2019, "TechCorp", "Senior Dev");
        manager1.insertMember(alumnus);
        
        // Create a Partner (ID: CB003)
        Member partner = factory.createMember("PARTNER", "Sarah Lee", "2023-01-20", "Innovate Inc.", "Jane Doe", "Gold");
        manager1.insertMember(partner);
        
        // Show the list after insertion
        manager1.listAllMembers();


        // --- 3. Interface (Activity) Demonstration (Requirement 3) ---
        System.out.println("--- 3. INTERFACE (ACTIVITY) IMPLEMENTATION ---");
        Activity monthlyMeeting = new Meeting("Monthly Member Sync", "2025-11-30", 90);
        monthlyMeeting.schedule();
        System.out.println("Activity Description: " + monthlyMeeting.describe());


        // --- 4. Searching and Updating (CRUD - Read/Update) Demonstration (Req 6) ---
        System.out.println("\n--- 4. SEARCHING & UPDATING (READ/UPDATE) ---");
        
        // Search
        String searchId = "CB001";
        Member foundMember = manager1.searchMember(searchId);
        
        if (foundMember != null) {
            // Update common field (name)
            manager1.updateMember(searchId, "Alexander J. P.");
            
            // Update specific field (Major)
            if (foundMember instanceof Student) {
                ((Student) foundMember).updateMajor("Software Engineering");
                System.out.println("CRUD: Updated Student major for " + foundMember.getName());
            }

            // Search again to verify changes
            System.out.println("\nUpdated details:");
            foundMember.displayDetails();
        }


        // --- 5. Iterator Pattern Demonstration (Requirement 4) ---
        System.out.println("\n--- 5. ITERATOR PATTERN DEMO ---");
        int count = 0;
        Iterator<Member> memberIter = manager1.iterator();
        while (memberIter.hasNext()) {
            Member member = memberIter.next();
            System.out.println("Iterating Member [" + (++count) + "]: " + member.getName() + " (" + member.getMemberType() + ")");
        }


        // --- 6. Deletion (CRUD - Delete) Demonstration (Requirement 6) ---
        System.out.println("\n--- 6. DELETION (DELETE) ---");
        String deleteId = "CB003";
        manager1.deleteMember(deleteId);
        
        // Verify deletion
        manager1.listAllMembers();

        // --- 7. Final Save (Requirement 5) ---
        System.out.println("--- 7. FINAL SAVE ---");
        manager1.saveMembers();

        // --- 8. Reload Demonstration (Persistence) ---
        // Simulate a new run by resetting the static instance (or just running Main again)
        System.out.println("\n--- 8. RELOAD DEMO (PERSISTENCE) ---");
        MemberSystemManager.resetInstance(); // Reset singleton for demo purposes
        MemberSystemManager newManager = MemberSystemManager.getInstance();
        newManager.listAllMembers();
    }
}