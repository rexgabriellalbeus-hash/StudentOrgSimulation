# StudentOrgSimulation

A Java program which simulates how students with different courses have different opportunities when it comes to joining an organization.

**Simulation of Student Organization Membership and Management at Ateneo de Naga University**
CSMC211 – Object-Oriented Programming & Design, Final Project (December 2026)

**Group members**
- Rex Gabriel L. Albeus
- Renz Bryan P. Balondo
- Nico Al Ignatius V. Cepeda
- Lander D. Sto. Domingo

## About

The simulation models the membership process of two kinds of student organizations:

- **Co-curricular organizations:** enrolled students are automatically made members based on their college or program. No application is needed.
- **Extra-curricular organizations:** students apply for membership, and an administrator reviews the application.

Active members can also apply as an **officer** or **volunteer**. Applications are recorded by category only (no specific positions). An administrator can update application statuses and set memberships to Active or Inactive. Only currently enrolled students can participate: inactive students are restricted, and graduated students are blocked.

All data is fictional, held in memory, and does not affect any real university records.

## Repository structure
```
.
├── README.md
└── StudentOrgSimulation/
    ├── Main.java              Program flow, menus, and sample data
    ├── Status.java            Status constants (enrollment, application, membership)
    ├── Reviewable.java        Interface: approve(), reject(), disqualify()
    ├── User.java              Abstract class, parent of Student and Administrator
    ├── Student.java
    ├── Administrator.java
    ├── Organization.java      Abstract class, parent of the two organization types
    ├── CoCurricularOrg.java
    ├── ExtraCurricularOrg.java
    ├── Application.java       Abstract class, implements Reviewable
    ├── MembershipApp.java
    ├── OfficerApp.java
    ├── VolunteerApp.java
    └── Membership.java
```

## Course

Department of Computer Science, College of Computer Studies, Ateneo de Naga University
CSMC211 – Object-Oriented Programming & Design
