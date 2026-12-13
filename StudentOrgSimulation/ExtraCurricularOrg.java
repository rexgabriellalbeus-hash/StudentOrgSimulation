public class ExtraCurricularOrg extends Organization {
    private final String membershipRequirements;

    public ExtraCurricularOrg(String id, String name, String requirements) {
        super(id, name);
        this.membershipRequirements = requirements;
    }

    public String getMembershipRequirements() { return membershipRequirements; }

    public boolean checkRequirements(Student s) {
        return Status.ANY.equalsIgnoreCase(membershipRequirements)
                || membershipRequirements.equalsIgnoreCase(s.getCollege())
                || membershipRequirements.equalsIgnoreCase(s.getProgram());
    }

    @Override
    public void registerMember(Student s) {
        if (s.isEligible() && checkRequirements(s)) addMembership(s);
    }

    @Override
    public String getType() { return "Extra-Curricular (requirement: " + membershipRequirements + ")"; }
}
