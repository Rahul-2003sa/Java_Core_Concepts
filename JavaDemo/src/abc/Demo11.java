package abc;

import java.util.ArrayList;
import java.util.Scanner;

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
    Clerk() {
        salary = 25000;
        desig = "Clerk";
    }
    void raiseSalary() {
        salary = salary + 5000;
    }
}

class Tester extends Emp {
    Tester() {
        salary = 40000;
        desig = "Tester";
    }
    void raiseSalary() {
        salary = salary + 5000;
    }
}

class Developer extends Emp {
    Developer() {
        salary = 70000;
        desig = "Developer";
    }
    void raiseSalary() {
        salary = salary + 5000;
    }
}

class Manager extends Emp {
    Manager() {
        salary = 90000;
        desig = "Manager";
    }
    void raiseSalary() {
        salary = salary + 5000;
    }
}

public class Demo11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch1, ch2 = 0;
        ArrayList<Emp> AL = new ArrayList<Emp>();

        do {
            System.out.println("1 ) Create ");
            System.out.println("2 ) Display ");
            System.out.println("3 ) Raise Salary ");
            System.out.println("4 ) Search ");
            System.out.println("5 ) Exit ");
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
                    for (Emp e : AL) {
                        e.display();
                        System.out.println("-----------------");
                    }
                }
            }

            if (ch1 == 3) {
                System.out.print("Enter Employee ID to raise salary: ");
                int id = sc.nextInt();
                boolean found = false;
                for (Emp e : AL) {
                    if (e.uid == id) {
                        e.raiseSalary();
                        System.out.println("Salary raised successfully!");
                        e.display();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Employee with ID " + id + " not found.");
                }
            }

            if (ch1 == 4) {
                System.out.print("Enter Employee ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;
                for (Emp e : AL) {
                    if (e.uid == searchId) {
                        e.display();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Employee with ID " + searchId + " not found.");
                }
            }

            if (ch1 == 5) {
                System.out.println("Thank you.....!");
                System.exit(0);
            }

        } while (true);
    }
}
