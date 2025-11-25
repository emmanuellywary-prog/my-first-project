import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String FILE_NAME = "employees.txt";
        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        // Load employees from file if available
        EmployeeFileHandler.loadFromFile(FILE_NAME, manager.getEmployeeList());

        int choice;
        do {
            System.out.println("\n==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Clear newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    manager.addEmployee(new Employee(id, name, age, dept, salary));
                    EmployeeFileHandler.saveToFile(FILE_NAME, manager.getEmployeeList());
                    System.out.println("✅ Employee added and saved.");
                    break;

                case 2:
                    manager.displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    if (manager.updateEmployee(updateId, newName, newAge, newDept, newSalary)) {
                        EmployeeFileHandler.saveToFile(FILE_NAME, manager.getEmployeeList());
                        System.out.println("✅ Employee updated and saved.");
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();

                    if (manager.removeEmployee(removeId)) {
                        EmployeeFileHandler.saveToFile(FILE_NAME, manager.getEmployeeList());
                        System.out.println("✅ Employee removed and saved.");
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                    break;

                case 5:
                    EmployeeFileHandler.saveToFile(FILE_NAME, manager.getEmployeeList());
                    System.out.println("💾 All data saved. Exiting...");
                    break;

                default:
                    System.out.println("⚠ Invalid choice, try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}