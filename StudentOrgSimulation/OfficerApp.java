public class OfficerApp extends Application {
    public OfficerApp(Student s, Organization org) { super(s, org); }

    @Override public String getCategory() { return "Officer"; }

    @Override
    public boolean validate() {
        return getStudent().isEligible() && getOrganization().hasActiveMember(getStudent());
    }
}
