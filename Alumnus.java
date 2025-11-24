/**
 * Concrete Member implementation for Alumni.
 */
public class Alumnus extends Member {
    private int graduationYear;
    private String company;
    private String role;

    public Alumnus(String memberId, String name, String joinDate, int graduationYear, String company, String role) {
        super(memberId, name, joinDate);
        this.graduationYear = graduationYear;
        this.company = company;
        this.role = role;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Member Type: Alumnus | Name: %s | Grad Year: %d | Company: %s | Role: %s\n",
                getName(), graduationYear, company, role);
    }

    // Requirement 6: Specific update method for Alumnus
    public void updateRole(String newRole) {
        this.role = newRole;
    }
}