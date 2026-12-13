public class MembershipApp extends Application {
    private final ExtraCurricularOrg extraOrg;

    public MembershipApp(Student s, ExtraCurricularOrg org) {
        super(s, org);
        this.extraOrg = org;
    }

    @Override public String getCategory() { return "Membership"; }

    @Override
    public boolean validate() {
        return getStudent().isEligible() && extraOrg.checkRequirements(getStudent());
    }

    @Override
    protected void onAccepted() {
        extraOrg.registerMember(getStudent()); // creates the Membership
    }
}
