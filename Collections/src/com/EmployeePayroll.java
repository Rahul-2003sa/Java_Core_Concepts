package com;

import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " | " + name + " | " + salary;
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<Employee>();

        // Static employee data
        employees.add(new Employee(101, "Rahul", 50000));
        employees.add(new Employee(102, "Anita", 75000));
        employees.add(new Employee(103, "Kiran", 45000));
        employees.add(new Employee(104, "Suresh", 90000));
        employees.add(new Employee(105, "Meena", 60000));

        // Display all employees
        System.out.println("---- Employee Payroll ----");
        for(Employee e : employees) {
            System.out.println(e);
        }

        // Find highest and lowest salary
        Employee highest = employees.get(0);
        Employee lowest = employees.get(0);

        for(Employee e : employees) {
            if(e.salary > highest.salary) {
                highest = e;
            }
            if(e.salary < lowest.salary) {
                lowest = e;
            }
        }

        System.out.println("\nHighest Salary: " + highest.name + " (" + highest.salary + ")");
        System.out.println("Lowest Salary : " + lowest.name + " (" + lowest.salary + ")");
    }
}
