public class Administrator extends User {
    private final String passcode;

    public Administrator(String id, String first, String last, String passcode) {
        super(id, first, last);
        this.passcode = passcode;
    }

    public boolean login(String attempt) {
        return passcode.equals(attempt);
    }

    public void updateMembershipStatus(Membership m, String newStatus) {
        if (m.updateStatus(newStatus)) {
            notifyStudent(m.getStudent(), "Your membership in " + m.getOrganization().getOrganizationName()
                    + " is now " + m.getStatus() + ".");
        } else {
            System.out.println("Invalid membership status.");
        }
    }

    public void reviewApplication(Application app, String newStatus) {
        app.setReviewer(this);
        switch (newStatus) {
            case Status.ACCEPTED:     app.approve(); break;
            case Status.REJECTED:     app.reject(); break;
            case Status.DISQUALIFIED: app.disqualify(); break;
            case Status.PENDING:      app.resetToPending(); break;
            default: System.out.println("Invalid application status."); return;
        }
        notifyStudent(app.getStudent(), app.describe() + " is now " + app.getStatus() + ".");
    }

    public void notifyStudent(Student s, String message) {
        s.receiveNotification(message);
        System.out.println("[Notification sent to " + s.getFullName() + "] " + message);
    }
}
