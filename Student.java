/**
 * Concrete Member implementation for Students.
 */
public class Student extends Member {
    private String studentId;
    private String major;
    private int graduationYear;

    public Student(String memberId, String name, String joinDate, String studentId, String major, int graduationYear) {
        super(memberId, name, joinDate);
        this.studentId = studentId;
        this.major = major;
        this.graduationYear = graduationYear;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Member Type: Student | Name: %s | ID: %s | Major: %s | Grad Year: %d\n",
                getName(), studentId, major, graduationYear);
    }

    // Requirement 6: Specific update method for Student
    public void updateMajor(String newMajor) {
        this.major = newMajor;
        super.updateDetails(getName()); // Update base class (name) is also possible
    }

    public String getMajor() { return major; }
}