package com;

import java.util.Iterator;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class Queries {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 1. Select all employees
        Query<Employee> q1 = session.createQuery("from Employee", Employee.class);
        printResults("All Employees", q1.list());

        // 2. Select employee by ID
        Query<Employee> q2 = session.createQuery("from Employee e where e.id = :id", Employee.class);
        q2.setParameter("id", 101);
        printResults("Employee with ID=101", q2.list());

        // 3. Select employees by designation
        Query<Employee> q3 = session.createQuery("from Employee e where e.designation = :des", Employee.class);
        q3.setParameter("des", "Developer");
        printResults("Employees with designation=Developer", q3.list());

        // 4. Select employees with salary greater than 30000
        Query<Employee> q4 = session.createQuery("from Employee e where e.salary > :sal", Employee.class);
        q4.setParameter("sal", 30000);
        printResults("Employees with salary > 30000", q4.list());

        // 5. Order employees by salary
        Query<Employee> q5 = session.createQuery("from Employee e order by e.salary desc", Employee.class);
        printResults("Employees ordered by salary DESC", q5.list());

        // 6. Select only names (single column)
        Query<String> q6 = session.createQuery("select e.name from Employee e", String.class);
        printSimple("Employee Names", q6.list());

        // 7. Count total employees
        Query<Long> q7 = session.createQuery("select count(e.id) from Employee e", Long.class);
        System.out.println("Total Employees: " + q7.uniqueResult());

        // 8. Find max salary
        Query<Integer> q8 = session.createQuery("select max(e.salary) from Employee e", Integer.class);
        System.out.println("Max Salary: " + q8.uniqueResult());

        // 9. Find employees between ages 25 and 35
        Query<Employee> q9 = session.createQuery("from Employee e where e.age between :min and :max", Employee.class);
        q9.setParameter("min", 25);
        q9.setParameter("max", 35);
        printResults("Employees aged between 25 and 35", q9.list());

        // 10. Update salary for a designation
        Query q10 = session.createQuery("update Employee set salary = salary + 5000 where designation = :des");
        q10.setParameter("des", "Developer");
        int updated = q10.executeUpdate();
        System.out.println(updated + " employees' salaries updated.");

        tx.commit();
        session.close();
        factory.close();
    }

    // Helper method to print list of employees using iterator
    private static void printResults(String title, List<Employee> list) {
        System.out.println("\n--- " + title + " ---");
        Iterator<Employee> itr = list.iterator();
        while (itr.hasNext()) {
            Employee e = itr.next();
            System.out.println("ID: " + e.getId() 
                             + ", Name: " + e.getName() 
                             + ", Age: " + e.getAge() 
                             + ", Salary: " + e.getSalary() 
                             + ", Designation: " + e.getDesignation());
        }
    }

    // Helper for single column
    private static void printSimple(String title, List<?> list) {
        System.out.println("\n--- " + title + " ---");
        Iterator<?> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
