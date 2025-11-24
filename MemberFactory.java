/**
 * Requirement 4: Create class that applies Factory design pattern.
 * MemberFactory handles the creation logic for different types of Member objects.
 */
public class MemberFactory {

    private static int nextId = 1;

    /**
     * Creates a new Member object based on the given type.
     * @param type The type of member to create (Student, Alumnus, Partner).
     * @param name The name of the member.
     * @param data An array of additional required data specific to the member type.
     * @return A concrete Member object, or null if the type is unknown.
     */
    public Member createMember(String type, String name, String joinDate, Object... data) {
        String memberId = String.format("CB%03d", nextId++);

        return switch (type.toUpperCase()) {
            case "STUDENT" -> {
                // data: [studentId, major, graduationYear]
                yield new Student(memberId, name, joinDate, (String) data[0], (String) data[1], (int) data[2]);
            }
            case "ALUMNUS" -> {
                // data: [graduationYear, company, role]
                yield new Alumnus(memberId, name, joinDate, (int) data[0], (String) data[1], (String) data[2]);
            }
            case "PARTNER" -> {
                // data: [companyName, contactPerson, partnershipTier]
                yield new Partner(memberId, name, joinDate, (String) data[0], (String) data[1], (String) data[2]);
            }
            default -> null;
        };
    }
}