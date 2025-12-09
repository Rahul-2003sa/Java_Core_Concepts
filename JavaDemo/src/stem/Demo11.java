package stem;


import java.util.*;
import java.util.stream.Collectors;

abstract class Emp {
    Scanner sc = new Scanner(System.in);
    int uid, age;
    String name;
    double salary;
    String desig;

    Emp() {
        System.out.println("Enter ID :"); uid = sc.nextInt();
        System.out.println("Enter Name :"); name = sc.next();
        System.out.println("Enter AGE :"); age = sc.nextInt();
    }

    public void display() {
        System.out.println("ID :" + uid);
        System.out.println("NAME :" + name);
        System.out.println("Age :" + age);
        System.out.println("Salary :" + salary);
        System.out.println("Designation :" + desig);
    }

    abstract void raiseSalary();
}

class Clerk extends Emp {
    Clerk() { salary = 25000; desig = "Clerk"; }
    void raiseSalary() { salary = salary + 5000; }
}

class Tester extends Emp {
    Tester() { salary = 40000; desig = "Tester"; }
    void raiseSalary() { salary = salary + 5000; }
}

class Developer extends Emp {
    Developer() { salary = 70000; desig = "Developer"; }
    void raiseSalary() { salary = salary + 5000; }
}

class Manager extends Emp {
    Manager() { salary = 90000; desig = "Manager"; }
    void raiseSalary() { salary = salary + 5000; }
}

public class Demo11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch1, ch2 = 0;
        ArrayList<Emp> AL = new ArrayList<>();

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 ) Create ");
            System.out.println("2 ) Display ");
            System.out.println("3 ) Raise Salary ");
            System.out.println("4 ) Search ");
            System.out.println("5 ) Highest Salary (Java 8) ");
            System.out.println("6 ) Sort by Salary (Java 8) ");
            System.out.println("7 ) Filter by Designation (Java 8) ");
            System.out.println("8 ) Average Salary (Java 8) ");
            System.out.println("9 ) Exit ");
            ch1 = sc.nextInt();

            if (ch1 == 1) {
                do {
                    System.out.println("   1 ) Clerk  ");
                    System.out.println("   2 ) Developer ");
                    System.out.println("   3 ) Tester  ");
                    System.out.println("   4 ) Manager ");
                    System.out.println("   5 ) Exit");
                    ch2 = sc.nextInt();
                    if (ch2 == 1) AL.add(new Clerk());
                    if (ch2 == 2) AL.add(new Developer());
                    if (ch2 == 3) AL.add(new Tester());
                    if (ch2 == 4) AL.add(new Manager());
                } while (ch2 != 5);
            }

            if (ch1 == 2) {
                if (AL.isEmpty()) {
                    System.out.println("No employees found!");
                } else {
                    AL.forEach(e -> {
                        e.display();
                        System.out.println("-----------------");
                    });
                }
            }

            if (ch1 == 3) {
                System.out.print("Enter Employee ID to raise salary: ");
                int id = sc.nextInt();
                AL.stream()
                        .filter(e -> e.uid == id)
                        .findFirst()
                        .ifPresentOrElse(e -> {
                            e.raiseSalary();
                            System.out.println("Salary raised successfully!");
                            e.display();
                        }, () -> System.out.println("Employee with ID " + id + " not found."));
            }

            if (ch1 == 4) {
                System.out.print("Enter Employee ID to search: ");
                int searchId = sc.nextInt();
                AL.stream()
                        .filter(e -> e.uid == searchId)
                        .findFirst()
                        .ifPresentOrElse(Emp::display,
                                () -> System.out.println("Employee with ID " + searchId + " not found."));
            }

            // 🔥 Java 8 Features
            if (ch1 == 5) { // Highest Salary
                AL.stream()
                        .max(Comparator.comparingDouble(e -> e.salary))
                        .ifPresent(e -> {
                            System.out.println("Employee with Highest Salary:");
                            e.display();
                        });
            }

            if (ch1 == 6) { // Sort by Salary
                System.out.println("Employees sorted by Salary:");
                AL.stream()
                        .sorted(Comparator.comparingDouble(e -> e.salary))
                        .forEach(Emp::display);
            }

            if (ch1 == 7) { // Filter by designation
                System.out.println("Enter Designation to filter (Clerk/Developer/Tester/Manager): ");
                String desig = sc.next();
                List<Emp> filtered = AL.stream()
                        .filter(e -> e.desig.equalsIgnoreCase(desig))
                        .collect(Collectors.toList());
                if (filtered.isEmpty()) {
                    System.out.println("No employees found with designation: " + desig);
                } else {
                    filtered.forEach(Emp::display);
                }
            }

            if (ch1 == 8) { // Average Salary
                double avgSalary = AL.stream()
                        .mapToDouble(e -> e.salary)
                        .average()
                        .orElse(0.0);
                System.out.println("Average Salary of Employees: " + avgSalary);
            }

            if (ch1 == 9) {
                System.out.println("Thank you.....!");
                System.exit(0);
            }

        } while (true);
    }
}
