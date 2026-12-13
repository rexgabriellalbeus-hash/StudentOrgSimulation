import java.util.List;

public class CoCurricularOrg extends Organization {
    private final String assignedCollege;
    private final String assignedProgram;

    public CoCurricularOrg(String id, String name, String college, String program) {
        super(id, name);
        this.assignedCollege = college;
        this.assignedProgram = program;
    }

    public String getAssignedCollege() { return assignedCollege; }
    public String getAssignedProgram() { return assignedProgram; }

    private boolean covers(Student s) {
        boolean collegeOk = assignedCollege.equalsIgnoreCase(s.getCollege());
        boolean programOk = Status.ANY.equalsIgnoreCase(assignedProgram)
                || assignedProgram.equalsIgnoreCase(s.getProgram());
        return collegeOk && programOk;
    }

    @Override
    public void registerMember(Student s) {
        if (s.isEligible() && covers(s)) addMembership(s);
    }

    public void autoAssignMembers(List<Student> students) {
        for (Student s : students) registerMember(s);
    }

    @Override
    public String getType() { return "Co-Curricular"; }
}
