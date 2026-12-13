import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    private static final List<Student> students = new ArrayList<>();
    private static final List<CoCurricularOrg> coOrgs = new ArrayList<>();
    private static final List<ExtraCurricularOrg> extraOrgs = new ArrayList<>();
    private static final List<Application> applications = new ArrayList<>();
    private static final Administrator admin = new Administrator("ADM-001", "Office", "Admin", "admin123");

    public static void main(String[] args) {
        seedData();
        boolean running = true;
        while (running) {
            System.out.println("\n===== ADNU Student Organization Membership Simulation =====");
            System.out.println("1. Student");
            System.out.println("2. Administrator");
            System.out.println("0. Exit");
            switch (readInt("Select role: ")) {
                case 1: studentRole(); break;
                case 2: adminRole(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("Simulation ended.");
    }

    private static void seedData() {
        students.add(new Student("2023-0001", "Rex", "Albeus", "CCS", "BSCS", Status.ENROLLED));
        students.add(new Student("2023-0002", "Renz", "Balondo", "CCS", "BSCS", Status.ENROLLED));
        students.add(new Student("2023-0003", "Nico", "Cepeda", "CCS", "BSIT", Status.ENROLLED));
        students.add(new Student("2023-0004", "Lander", "Sto. Domingo", "CCS", "BSCS", Status.INACTIVE_STUDENT));
        students.add(new Student("2023-0005", "Maria", "Santos", "CN", "BSN", Status.ENROLLED));
        students.add(new Student("2019-0006", "Juan", "Dela Cruz", "CCS", "BSIT", Status.GRADUATED));

        coOrgs.add(new CoCurricularOrg("CO-01", "TACTICS", "CCS", Status.ANY));
        coOrgs.add(new CoCurricularOrg("CO-02", "Computer Science Society", "CCS", "BSCS"));
        coOrgs.add(new CoCurricularOrg("CO-03", "Nursing Society", "CN", Status.ANY));

        extraOrgs.add(new ExtraCurricularOrg("EX-01", "University Choir Office", Status.ANY));
        extraOrgs.add(new ExtraCurricularOrg("EX-02", "Robotics Club", "CCS"));
        extraOrgs.add(new ExtraCurricularOrg("EX-03", "Math Circle", "BSCS"));

        for (CoCurricularOrg o : coOrgs) o.autoAssignMembers(students);
    }

    private static void studentRole() {
        String id = readLine("Enter your student ID: ");
        Student s = findStudent(id);
        if (s == null) { System.out.println("Student not found."); return; }

        System.out.println("Welcome, " + s.getFullName() + ". Enrollment status: " + s.getEnrollmentStatus());
        if (!s.isEligible()) {
            System.out.println(s.eligibilityMessage());
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Co-Curricular organizations");
            System.out.println("2. Extra-Curricular organizations");
            System.out.println("3. My memberships");
            System.out.println("4. My applications");
            System.out.println("5. My notifications");
            System.out.println("0. Back");
            switch (readInt("Choice: ")) {
                case 1: coCurricularMenu(s); break;
                case 2: extraCurricularMenu(s); break;
                case 3: showStudentMemberships(s); break;
                case 4: showStudentApplications(s); break;
                case 5: showNotifications(s); break;
                case 0: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void coCurricularMenu(Student s) {
        System.out.println("\nCo-curricular organizations (membership is automatic, no application needed):");
        for (int i = 0; i < coOrgs.size(); i++) {
            CoCurricularOrg o = coOrgs.get(i);
            Membership m = o.findMembership(s);
            System.out.println("  " + (i + 1) + ". " + o.getOrganizationName()
                    + " [" + o.getAssignedCollege() + "/" + o.getAssignedProgram() + "] - "
                    + (m == null ? "not a member" : "member (" + m.getStatus() + ")"));
        }
        int c = readInt("Select organization (0 to go back): ");
        if (c < 1 || c > coOrgs.size()) return;
        organizationActions(s, coOrgs.get(c - 1), false);
    }

    private static void extraCurricularMenu(Student s) {
        System.out.println("\nExtra-curricular organizations:");
        for (int i = 0; i < extraOrgs.size(); i++) {
            ExtraCurricularOrg o = extraOrgs.get(i);
            Membership m = o.findMembership(s);
            System.out.println("  " + (i + 1) + ". " + o.getOrganizationName()
                    + " [requirement: " + o.getMembershipRequirements() + "] - "
                    + (m == null ? "not a member" : "member (" + m.getStatus() + ")"));
        }
        int c = readInt("Select organization (0 to go back): ");
        if (c < 1 || c > extraOrgs.size()) return;
        organizationActions(s, extraOrgs.get(c - 1), true);
    }

    private static void organizationActions(Student s, Organization org, boolean canApplyMembership) {
        System.out.println("\n" + org.getOrganizationName() + " - select application role");
        if (canApplyMembership) System.out.println("1. Membership");
        System.out.println("2. Officer");
        System.out.println("3. Volunteer");
        System.out.println("0. Back");
        int c = readInt("Choice: ");
        Application app = null;
        if (c == 1 && canApplyMembership) {
            if (org.findMembership(s) != null) {
                System.out.println("You already have a membership record in this organization.");
                return;
            }
            app = s.applyForMembership((ExtraCurricularOrg) org);
        } else if (c == 2) {
            app = s.applyForOfficer(org);
        } else if (c == 3) {
            app = s.applyForVolunteer(org);
        } else if (c == 0) {
            return;
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        if (app == null) return;
        if (hasPending(s, org, app.getCategory())) {
            System.out.println("You already have a PENDING " + app.getCategory() + " application for this organization.");
            return;
        }
        applications.add(app);
        System.out.println("Submitted: " + app);
        s.receiveNotification(app.describe() + " submitted. Status: " + app.getStatus()
                + ". You will be notified of updates.");
    }

    private static void showStudentMemberships(Student s) {
        System.out.println("\nYour memberships:");
        boolean any = false;
        List<Organization> all = new ArrayList<>();
        all.addAll(coOrgs);
        all.addAll(extraOrgs);
        for (Organization o : all) {
            Membership m = o.findMembership(s);
            if (m != null) { System.out.println("  " + m); any = true; }
        }
        if (!any) System.out.println("  (none)");
    }

    private static void showStudentApplications(Student s) {
        System.out.println("\nYour applications:");
        boolean any = false;
        for (Application a : applications)
            if (a.getStudent() == s) { System.out.println("  " + a); any = true; }
        if (!any) System.out.println("  (none)");
    }

    private static void showNotifications(Student s) {
        System.out.println("\nYour notifications:");
        if (s.getNotifications().isEmpty()) System.out.println("  (none)");
        for (String n : s.getNotifications()) System.out.println("  - " + n);
    }

    // ---------- ADMIN ROLE ----------
    private static void adminRole() {
        boolean ok = false;
        for (int attempt = 1; attempt <= 3 && !ok; attempt++) {
            ok = admin.login(readLine("Admin passcode (hint: admin123): "));
            if (!ok) System.out.println("Incorrect passcode (" + attempt + "/3).");
        }
        if (!ok) return;

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Administrator Module ---");
            System.out.println("1. Applications");
            System.out.println("2. Members");
            System.out.println("0. Back");
            switch (readInt("Choice: ")) {
                case 1: applicationsModule(); break;
                case 2: membersModule(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void applicationsModule() {
        System.out.println("\n--- Applications Module ---");
        if (applications.isEmpty()) { System.out.println("No applications submitted yet."); return; }
        for (Application a : applications) System.out.println("  " + a);

        String id = readLine("Enter application ID to update (blank to go back): ").trim();
        if (id.isEmpty()) return;
        Application target = null;
        for (Application a : applications)
            if (a.getApplicationID().equalsIgnoreCase(id)) target = a;
        if (target == null) { System.out.println("Application not found."); return; }

        System.out.println("Set status: 1.PENDING  2.REJECTED  3.DISQUALIFIED  4.ACCEPTED");
        String newStatus;
        switch (readInt("Choice: ")) {
            case 1: newStatus = Status.PENDING; break;
            case 2: newStatus = Status.REJECTED; break;
            case 3: newStatus = Status.DISQUALIFIED; break;
            case 4: newStatus = Status.ACCEPTED; break;
            default: System.out.println("Invalid choice."); return;
        }
        admin.reviewApplication(target, newStatus);
        System.out.println("Updated: " + target);
    }

    private static void membersModule() {
        System.out.println("\n--- Members Module ---");
        List<Membership> all = new ArrayList<>();
        for (Organization o : coOrgs) all.addAll(o.getMembers());
        for (Organization o : extraOrgs) all.addAll(o.getMembers());
        if (all.isEmpty()) { System.out.println("No membership records."); return; }
        for (Membership m : all) System.out.println("  " + m);

        String id = readLine("Enter membership ID to update (blank to go back): ").trim();
        if (id.isEmpty()) return;
        Membership target = null;
        for (Membership m : all)
            if (m.getMembershipID().equalsIgnoreCase(id)) target = m;
        if (target == null) { System.out.println("Membership not found."); return; }

        System.out.println("Set status: 1.ACTIVE  2.INACTIVE (e.g., graduated, shifted course, unenrolled)");
        int c = readInt("Choice: ");
        if (c == 1) admin.updateMembershipStatus(target, Status.ACTIVE);
        else if (c == 2) admin.updateMembershipStatus(target, Status.INACTIVE); // record is kept
        else System.out.println("Invalid choice.");
        System.out.println("Updated: " + target);
    }

    // ---------- helpers ----------
    private static Student findStudent(String id) {
        for (Student s : students)
            if (s.getUserID().equalsIgnoreCase(id.trim())) return s;
        return null;
    }

    private static boolean hasPending(Student s, Organization org, String category) {
        for (Application a : applications)
            if (a.getStudent() == s && a.getOrganization() == org
                    && a.getCategory().equals(category)
                    && Status.PENDING.equals(a.getStatus()))
                return true;
        return false;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) return 0;
        try {
            return Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine() : "";
    }
}
