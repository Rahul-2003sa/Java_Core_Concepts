package com;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
import java.util.LinkedHashSet;
 
import static org.junit.jupiter.api.Assertions.*;
 
public class Demoo {
 
    Clerk clerk;
    Developer developer;
    Tester tester;
    Manager manager;
 
    @BeforeEach
    public void setup() {
        clerk = new Clerk(1, "Alice", 25, 30000);
        developer = new Developer(2, "Bob", 28, 50000);
        tester = new Tester(3, "Charlie", 27, 40000);
        manager = new Manager(4, "Diana", 35, 70000);
    }
 
    @Test
    public void testEmployeeCreation() {
        assertEquals("Alice", clerk.name);
        assertEquals("Developer", developer.desig);
        assertEquals(40000, tester.getSalary());
        assertEquals(35, manager.age);
    }
 
    @Test
    public void testRaiseSalary() {
        double oldSalary = developer.getSalary();
        developer.raiseSalary(5000);
        assertEquals(oldSalary + 5000, developer.getSalary());
    }
 
    @Test
    public void testDuplicateEmployeesInSet() {
        LinkedHashSet<Emp> set = new LinkedHashSet<>();
        Emp e1 = new Clerk(5, "Tom", 24, 25000);
        Emp e2 = new Clerk(5, "Tom", 24, 25000);  // Same UID
 
        set.add(e1);
        set.add(e2);
 
        // Due to overridden equals & hashCode, only one will be added
        assertEquals(1, set.size());
    }
 
    @Test
    public void testRaiseSalaryPercentageEffect() {
        double oldSalary = tester.getSalary();
        double increment = 8000;
        tester.raiseSalary(increment);
        assertEquals(oldSalary + increment, tester.getSalary());
    }
 
    @Test
    public void testManagerDesignation() {
        assertEquals("Manager", manager.desig);
    }
}
 
 