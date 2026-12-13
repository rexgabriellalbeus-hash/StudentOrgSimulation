import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String college;
    private String program;
    private String enrollmentStatus;
    private final List<String> notifications = new ArrayList<>();

    public Student(String id, String first, String last,
                   String college, String program, String enrollmentStatus) {
        super(id, first, last);
        this.college = college;
        this.program = program;
        this.enrollmentStatus = enrollmentStatus;
    }

    public String getCollege() { return college; }
    public String getProgram() { return program; }
    public String getEnrollmentStatus() { return enrollmentStatus; }
    public void setEnrollmentStatus(String s) { this.enrollmentStatus = s; }
    public List<String> getNotifications() { return notifications; }
    public void receiveNotification(String msg) { notifications.add(msg); }

    public boolean isEligible() {
        return Status.ENROLLED.equals(enrollmentStatus);
    }

    public String eligibilityMessage() {
        if (Status.GRADUATED.equals(enrollmentStatus))
            return "Non-eligible: alumni/graduated students cannot participate in the simulation.";
        if (Status.INACTIVE_STUDENT.equals(enrollmentStatus))
            return "Restricted: inactive students are restricted from active participation.";
        return "Eligible.";
    }

    public Application applyForMembership(ExtraCurricularOrg org) {
        if (!isEligible()) { System.out.println(eligibilityMessage()); return null; }
        return new MembershipApp(this, org);
    }

    public Application applyForOfficer(Organization org) {
        if (!isEligible()) { System.out.println(eligibilityMessage()); return null; }
        if (!org.hasActiveMember(this)) {
            System.out.println("You need an ACTIVE membership in " + org.getOrganizationName()
                    + " to apply as an officer.");
            return null;
        }
        return new OfficerApp(this, org);
    }

    public Application applyForVolunteer(Organization org) {
        if (!isEligible()) { System.out.println(eligibilityMessage()); return null; }
        if (!org.hasActiveMember(this)) {
            System.out.println("You need an ACTIVE membership in " + org.getOrganizationName()
                    + " to apply as a volunteer.");
            return null;
        }
        return new VolunteerApp(this, org);
    }

    @Override
    public String toString() {
        return getUserID() + " | " + getFullName() + " | " + college + "/" + program
                + " | " + enrollmentStatus;
    }
}
