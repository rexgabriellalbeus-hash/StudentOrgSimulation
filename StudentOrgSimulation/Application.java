public abstract class Application implements Reviewable {
    private static int counter = 1;
    private final String applicationID;
    private String status;
    private final Student student;
    private final Organization organization;
    private Administrator reviewer;

    protected Application(Student student, Organization organization) {
        this.applicationID = String.format("A-%03d", counter++);
        this.student = student;
        this.organization = organization;
        this.status = Status.PENDING;
    }

    public String getApplicationID() { return applicationID; }
    public String getStatus() { return status; }
    public Student getStudent() { return student; }
    public Organization getOrganization() { return organization; }
    public Administrator getReviewer() { return reviewer; }
    public void setReviewer(Administrator a) { this.reviewer = a; }
    protected void setStatus(String s) { this.status = s; }

    public abstract String getCategory();

    public abstract boolean validate();

    public void resetToPending() { this.status = Status.PENDING; }

    @Override
    public void approve() {
        if (validate()) {
            status = Status.ACCEPTED;
            onAccepted();
        } else {
            status = Status.REJECTED;
            System.out.println("Requirement not met -> application cannot be accepted; marked REJECTED.");
        }
    }

    @Override
    public void reject() { status = Status.REJECTED; }

    @Override
    public void disqualify() { status = Status.DISQUALIFIED; }

    protected void onAccepted() {}

    public String describe() {
        return getCategory() + " application " + applicationID + " to " + organization.getOrganizationName();
    }

    @Override
    public String toString() {
        return applicationID + " | " + getCategory() + " | " + student.getFullName()
                + " -> " + organization.getOrganizationName()
                + " | " + status
                + " | reviewer: " + (reviewer == null ? "none yet" : reviewer.getFullName());
    }
}
