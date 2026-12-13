public class VolunteerApp extends Application {
    public VolunteerApp(Student s, Organization org) { super(s, org); }

    @Override public String getCategory() { return "Volunteer"; }

    @Override
    public boolean validate() {
        return getStudent().isEligible() && getOrganization().hasActiveMember(getStudent());
    }
}
