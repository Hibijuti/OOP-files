public abstract class Person {
    private String schoolId;
    private String firstName;
    private String lastName;
    private String uscEmail;

    public Person(String schoolId, String firstName, String lastName, String uscEmail) {
        this.schoolId = schoolId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.uscEmail = uscEmail;
    }

    // Getters and Setters
    public String getSchoolId() { return schoolId; }
    public void setSchoolId(String schoolId) { this.schoolId = schoolId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getUscEmail() { return uscEmail; }
    public void setUscEmail(String uscEmail) { this.uscEmail = uscEmail; }

    // Abstract method
    public abstract void displayInfo();
}
