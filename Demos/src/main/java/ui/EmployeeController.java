package ui;

import service.EmployeeService;
import model.Employee;
import java.util.Scanner;

public class EmployeeController {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Employee Portal");
        System.out.println("------------------------");

        while (true) {
            try {
                System.out.println("\n1. Create Employee");
                System.out.println("2. Display All Employees");
                System.out.println("3. Raise Salary");
                System.out.println("4. Reduce Salary");
                System.out.println("5. Delete Employee");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
               
                case 1: {
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Designation: ");
                    sc.nextLine();
                    String desig = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(id, name, age, desig, salary);
                    service.createEmployee(emp);
                    break;
                }
                case 2:
                    service.showAllEmployees();
                    break;
                case 3: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter increment amount: ");
                    double inc = sc.nextDouble();
                    service.raiseSalary(id, inc);
                    break;
                }
                case 4: {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter decrement amount: ");
                    double dec = sc.nextDouble();
                    service.reduceSalary(id, dec);
                    break;
                }
                case 5: {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteEmployee(id);
                    break;
                }
                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
                    break;
            }

                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
