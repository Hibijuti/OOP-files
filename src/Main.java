import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SchoolRecordManager manager = new SchoolRecordManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- School Record System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Staff");
            System.out.println("3. Display All Records");
            System.out.println("4. Display Single Record");
            System.out.println("5. Update Record");
            System.out.println("6. Delete Record");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> manager.addStudent();
                case 2 -> manager.addStaff();
                case 3 -> manager.displayAll();
                case 4 -> manager.displaySingle();
                case 5 -> manager.updateRecord();
                case 6 -> manager.deleteRecord();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
