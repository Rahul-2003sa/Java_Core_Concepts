// EmployeeMain.java

package com;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class EmployeeMain {
    public static void main(String[] args) {
        // Load Hibernate config
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        Emp emp = new Emp(name, salary);

        // Save employee
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(emp);
        tx.commit();

        System.out.println("✅ Employee saved with ID: " + emp.getId());

        session.close();
        factory.close();
        sc.close();
    }
}
