package com;
 
import java.util.*;
 
// Abstract Employee class
abstract class Emp {
    int uid, age;
    String name;
    double salary;
    String desig;
 
    // Constructor with parameters instead of Scanner input
    Emp(int uid, String name, int age, double salary, String desig) {
        this.uid = uid;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.desig = desig;
    }
 
    public void display() {
        System.out.println("ID :" + uid);
        System.out.println("NAME :" + name);
        System.out.println("Age :" + age);
        System.out.println("Salary :" + salary);
        System.out.println("Designation :" + desig);
    }
 
    public double getSalary() {
        return salary;
    }
 
    public void raiseSalary(double extrasalary) {
        double oldSalary = this.salary;
        this.salary += extrasalary;
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("The updated salary is: " + this.salary);
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }
 
    // Overriding equals and hashCode for UID comparison (used in Set)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Emp)) return false;
        Emp other = (Emp) obj;
        return uid == other.uid;
    }
 
    @Override
    public int hashCode() {
        return Objects.hash(uid);
    }
}
 
// Subclasses
class Clerk extends Emp {
    public Clerk(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Clerk");
    }
}
 
class Developer extends Emp {
    public Developer(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Developer");
    }
}
 
class Tester extends Emp {
    public Tester(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Tester");
    }
}
 
class Manager extends Emp {
    public Manager(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Manager");
    }
}
 
public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch1, ch2;
        LinkedHashSet<Emp> employees = new LinkedHashSet<>();
 
        do {
            System.out.println("1) Create Employee");
            System.out.println("2) Display All");
            System.out.println("3) Raise Salary");
            System.out.println("4) Exit");
            System.out.print("Enter your choice: ");
            ch1 = sc.nextInt();
 
            switch (ch1) {
                case 1:
                    do {
                        System.out.println("  1) Clerk");
                        System.out.println("  2) Developer");
                        System.out.println("  3) Tester");
                        System.out.println("  4) Manager");
                        System.out.println("  5) Back to Main Menu");
                        ch2 = sc.nextInt();
 
                        if (ch2 >= 1 && ch2 <= 4) {
                            System.out.print("Enter ID: ");
                            int uid = sc.nextInt();
                            System.out.print("Enter Name: ");
                            String name = sc.next();
                            System.out.print("Enter Age: ");
                            int age = sc.nextInt();
                            System.out.print("Enter Salary: ");
                            double salary = sc.nextDouble();
 
                            Emp emp = null;
                            switch (ch2) {
                                case 1: emp = new Clerk(uid, name, age, salary); break;
                                case 2: emp = new Developer(uid, name, age, salary); break;
                                case 3: emp = new Tester(uid, name, age, salary); break;
                                case 4: emp = new Manager(uid, name, age, salary); break;
                            }
 
                            if (!employees.add(emp)) {
                                System.out.println("Employee with same ID already exists!");
                            } else {
                                System.out.println("Employee added successfully.");
                            }
                        }
                    } while (ch2 != 5);
                    break;
 
                case 2:
                    for (Emp e : employees) {
                        e.display();
                        System.out.println("--------------------");
                    }
                    break;
 
                case 3:
                    System.out.print("Enter Employee ID to raise salary: ");
                    int empId = sc.nextInt();
                    boolean found = false;
                    for (Emp e : employees) {
                        if (e.uid == empId) {
                            System.out.print("Enter amount to increase: ");
                            double inc = sc.nextDouble();
                            e.raiseSalary(inc);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found!");
                    }
                    break;
 
                case 4:
                    System.out.println("Thank you!");
                    break;
 
                default:
                    System.out.println("Invalid choice!");
            }
        } while (ch1 != 4);
 
        sc.close();
    }
}