package com;

import java.util.*;
import java.io.*;

class Emp {
    Scanner sc = new Scanner(System.in);
    int uid, age;
    String name;
    double salary;
    String desig;

    // No-arg constructor (for interactive input)
    Emp() {
        System.out.println("Enter ID: ");   uid = sc.nextInt();
        System.out.println("Enter Name: "); name = sc.next();
        System.out.println("Enter Age: ");  age = sc.nextInt();
    }

    // Parameterized constructor (for tests)
    Emp(int uid, String name, int age, double salary, String desig) {
        this.uid = uid;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.desig = desig;
    }

    public void display() {
        System.out.println("ID: " + uid);
        System.out.println("NAME: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + desig);
    }
}

// ----------------- Clerk -----------------
class Clerk extends Emp {
    Clerk() {
        super();
        System.out.println("Enter salary: ");
        salary = sc.nextDouble();
        desig = "Clerk";
    }

    Clerk(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Clerk");
    }

    void raisesalary(double extrasalary) {
        double oldSalary = salary;
        salary += extrasalary;
        System.out.println("The updated salary is: " + salary);
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }

    void raisesalary() {
        System.out.println("How much do you want to increase:");
        double extrasalary = sc.nextDouble();
        raisesalary(extrasalary);
    }
}

// ----------------- Developer -----------------
class Developer extends Emp {
    Developer() {
        super();
        System.out.println("Enter salary: ");
        salary = sc.nextDouble();
        desig = "Developer";
    }

    Developer(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Developer");
    }

    void raisesalary(double extrasalary) {
        double oldSalary = salary;
        salary += extrasalary;
        System.out.println("The updated salary is: " + salary);
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }

    void raisesalary() {
        System.out.println("How much do you want to increase:");
        double extrasalary = sc.nextDouble();
        raisesalary(extrasalary);
    }
}

// ----------------- Tester -----------------
class Tester extends Emp {
    Tester() {
        super();
        System.out.println("Enter salary: ");
        salary = sc.nextDouble();
        desig = "Tester";
    }

    Tester(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Tester");
    }

    void raisesalary(double extrasalary) {
        double oldSalary = salary;
        salary += extrasalary;
        System.out.println("The updated salary is: " + salary);
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }

    void raisesalary() {
        System.out.println("How much do you want to increase:");
        double extrasalary = sc.nextDouble();
        raisesalary(extrasalary);
    }
}

// ----------------- Manager -----------------
class Manager extends Emp {
    Manager() {
        super();
        System.out.println("Enter salary: ");
        salary = sc.nextDouble();
        desig = "Manager";
    }

    Manager(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Manager");
    }

    void raisesalary(double extrasalary) {
        double oldSalary = salary;
        salary += extrasalary;
        System.out.println("The updated salary is: " + salary);
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }

    void raisesalary() {
        System.out.println("How much do you want to increase:");
        double extrasalary = sc.nextDouble();
        raisesalary(extrasalary);
    }
}

// ----------------- Main Program -----------------
public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch1, ch2 = 0;
        LinkedHashSet<Emp> al = new LinkedHashSet<>();

        do {
            System.out.println("1) Create ");
            System.out.println("2) Display ");
            System.out.println("3) Raise Salary ");
            System.out.println("4) Exit ");
            ch1 = sc.nextInt();

            if (ch1 == 1) {
                do {
                    System.out.println("  1) Clerk");
                    System.out.println("  2) Developer");
                    System.out.println("  3) Tester");
                    System.out.println("  4) Manager");
                    System.out.println("  5) Exit");
                    ch2 = sc.nextInt();

                    if (ch2 == 1) al.add(new Clerk());
                    if (ch2 == 2) al.add(new Developer());
                    if (ch2 == 3) al.add(new Tester());
                    if (ch2 == 4) al.add(new Manager());

                } while (ch2 != 5);
            }

            if (ch1 == 2) {
                for (Emp e : al) e.display();
            }

            if (ch1 == 3) {
                for (Emp e : al) {
                    e.display();
                    if (e instanceof Clerk) ((Clerk) e).raisesalary();
                    if (e instanceof Developer) ((Developer) e).raisesalary();
                    if (e instanceof Tester) ((Tester) e).raisesalary();
                    if (e instanceof Manager) ((Manager) e).raisesalary();
                }
            }

            if (ch1 == 4) {
                System.out.println("Thank you!");
                System.exit(0);
            }

        } while (ch1 != 4);
    }
}
