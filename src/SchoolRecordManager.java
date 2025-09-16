import java.util.ArrayList;
import java.util.Scanner;

public class SchoolRecordManager {
    private ArrayList<Person> records = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {
        System.out.print("Enter School ID: ");
        String id = sc.nextLine();
        System.out.print("Enter First Name: ");
        String fn = sc.nextLine();
        System.out.print("Enter Last Name: ");
        String ln = sc.nextLine();
        System.out.print("Enter USC Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Year: ");
        int year = sc.nextInt(); sc.nextLine();

        records.add(new Student(id, fn, ln, email, course, year));
        System.out.println("Student added successfully!");
    }

    // Add Staff
    public void addStaff() {
        System.out.print("Enter School ID: ");
        String id = sc.nextLine();
        System.out.print("Enter First Name: ");
        String fn = sc.nextLine();
        System.out.print("Enter Last Name: ");
        String ln = sc.nextLine();
        System.out.print("Enter USC Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        records.add(new Staff(id, fn, ln, email, dept));
        System.out.println("Staff added successfully!");
    }

    // Display All Records
    public void displayAll() {
        if (records.isEmpty()) {
            System.out.println("No records found!");
            return;
        }
        for (Person p : records) {
            p.displayInfo();
        }
    }

    // Display Single Record
    public void displaySingle() {
        System.out.print("Enter School ID: ");
        String id = sc.nextLine();
        for (Person p : records) {
            if (p.getSchoolId().equals(id)) {
                p.displayInfo();
                return;
            }
        }
        System.out.println("Record not found!");
    }

    // Update Record
    public void updateRecord() {
        System.out.print("Enter School ID to update: ");
        String id = sc.nextLine();
        for (Person p : records) {
            if (p.getSchoolId().equals(id)) {
                System.out.print("Enter new First Name: ");
                p.setFirstName(sc.nextLine());
                System.out.print("Enter new Last Name: ");
                p.setLastName(sc.nextLine());
                System.out.print("Enter new USC Email: ");
                p.setUscEmail(sc.nextLine());

                if (p instanceof Student) {
                    Student s = (Student) p;
                    System.out.print("Enter new Course: ");
                    s.setCourse(sc.nextLine());
                    System.out.print("Enter new Year: ");
                    s.setYear(sc.nextInt()); sc.nextLine();
                } else if (p instanceof Staff) {
                    Staff st = (Staff) p;
                    System.out.print("Enter new Department: ");
                    st.setDepartment(sc.nextLine());
                }
                System.out.println("Record updated!");
                return;
            }
        }
        System.out.println("Record not found!");
    }

    // Delete Record
    public void deleteRecord() {
        System.out.print("Enter School ID to delete: ");
        String id = sc.nextLine();
        for (Person p : records) {
            if (p.getSchoolId().equals(id)) {
                records.remove(p);
                System.out.println("Record deleted!");
                return;
            }
        }
        System.out.println("Record not found!");
    }
}
