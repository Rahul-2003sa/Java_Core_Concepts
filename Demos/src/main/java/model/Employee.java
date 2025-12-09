package model;

public class Employee {
    private int id;
    private String name;
    private int age;
    private String designation;
    private double salary;

    public Employee(int id, String name, int age, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age +
                           ", Designation: " + designation + ", Salary: " + salary);
    }
}
