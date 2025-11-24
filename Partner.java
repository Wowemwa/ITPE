/**
 * Concrete Member implementation for Partners.
 */
public class Partner extends Member {
    private String companyName;
    private String contactPerson;
    private String partnershipTier; // e.g., Gold, Silver, Bronze

    public Partner(String memberId, String name, String joinDate, String companyName, String contactPerson, String partnershipTier) {
        super(memberId, name, joinDate);
        this.companyName = companyName;
        this.contactPerson = contactPerson;
        this.partnershipTier = partnershipTier;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Member Type: Partner | Contact: %s | Company: %s | Tier: %s | POC: %s\n",
                getName(), companyName, partnershipTier, contactPerson);
    }

    // Requirement 6: Specific update method for Partner
    public void updateTier(String newTier) {
        this.partnershipTier = newTier;
    }
}