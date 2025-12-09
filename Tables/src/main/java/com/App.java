package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Load Hibernate config
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        // Take Address input
        System.out.print("Enter city: ");
        String city = sc.nextLine();

        System.out.print("Enter state: ");
        String state = sc.nextLine();

        Address addr = new Address();
        addr.setCity(city);
        addr.setState(state);

        // Take Student input
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        Student student = new Student();
        student.setName(name);
        student.setAddress(addr);

        // Open session
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Save Student (Address saved automatically due to CascadeType.ALL)
        session.save(student);

        tx.commit();
        session.close();
        factory.close();

        sc.close();

        System.out.println("✅ Student and Address saved successfully!");
    }
}
