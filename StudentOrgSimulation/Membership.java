public class Membership {
    private static int counter = 1;
    private final String membershipID;
    private final Student student;
    private final Organization organization;
    private String status;

    public Membership(Student student, Organization organization) {
        this.membershipID = String.format("M-%03d", counter++);
        this.student = student;
        this.organization = organization;
        this.status = Status.ACTIVE;
    }

    public String getMembershipID() { return membershipID; }
    public Student getStudent() { return student; }
    public Organization getOrganization() { return organization; }
    public String getStatus() { return status; }
    public boolean isActive() { return Status.ACTIVE.equals(status); }

    public boolean updateStatus(String newStatus) {
        if (Status.ACTIVE.equals(newStatus) || Status.INACTIVE.equals(newStatus)) {
            this.status = newStatus;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return membershipID + " | " + student.getFullName() + " -> "
                + organization.getOrganizationName() + " | " + status;
    }
}
