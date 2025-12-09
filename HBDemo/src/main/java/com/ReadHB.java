package com;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javassist.bytecode.Descriptor.Iterator;

public class ReadHB {
    public static void main(String[] args) {
        // Setup Hibernate
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // HQL query to read all employees
        List<Employee> employees = session.createQuery("from Employee", Employee.class).list();

        // Display results
        for (Employee e : employees) {
            System.out.println("ID: " + e.getId() + ", Name: " + e.getName() 
                               + ", Age: " + e.getAge() + ", Salary: " + e.getSalary()
                               + ", Designation: " + e.getDesignation());
        }
        
        List query=session.createQuery("from Employee").list();
        Iterator i=(Iterator) query.iterator();
        while(i.hasNext()) {
        	System.out.print(i.next());
        }

        tx.commit();
        session.close();
        factory.close();
    }
}
