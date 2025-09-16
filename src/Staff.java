public class Staff extends Person {
    private String department;

    public Staff(String schoolId, String firstName, String lastName, String uscEmail, String department) {
        super(schoolId, firstName, lastName, uscEmail);
        this.department = department;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public void displayInfo() {
        System.out.println("Staff: " + getSchoolId() + " | " + getFirstName() + " " + getLastName()
                + " | Department: " + getDepartment() + " | " + getUscEmail());
    }
}
