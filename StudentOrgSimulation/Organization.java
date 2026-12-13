import java.util.ArrayList;
import java.util.List;

public abstract class Organization {
    private final String organizationID;
    private final String organizationName;
    private final List<Membership> members = new ArrayList<>();

    protected Organization(String id, String name) {
        this.organizationID = id;
        this.organizationName = name;
    }

    public String getOrganizationID() { return organizationID; }
    public String getOrganizationName() { return organizationName; }
    public List<Membership> getMembers() { return members; }

    public abstract void registerMember(Student s);

    public abstract String getType();

    public Membership findMembership(Student s) {
        for (Membership m : members)
            if (m.getStudent() == s) return m;
        return null;
    }

    public boolean hasActiveMember(Student s) {
        Membership m = findMembership(s);
        return m != null && m.isActive();
    }

    protected void addMembership(Student s) {
        if (findMembership(s) == null) members.add(new Membership(s, this));
    }

    @Override
    public String toString() {
        return organizationID + " | " + organizationName + " (" + getType() + ")";
    }
}
