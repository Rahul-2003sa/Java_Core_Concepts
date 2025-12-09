package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class MainApp {
     public static void main(String args[]) {
    	 Configuration cfg=new Configuration();
    	 cfg.configure("hibernate.cfg.xml");
    	 SessionFactory factory=cfg.buildSessionFactory();
    	 Session session=factory.openSession();
    	 Transaction tx=session.beginTransaction();
    	 Employee e=new Employee();
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter the ID");int id=sc.nextInt();
    	 System.out.println("Enter the Name");String name=sc.next();
    	 System.out.println("Enter the age");int age=sc.nextInt();
    	 System.out.println("Enter the salary");int salary=sc.nextInt();
    	 System.out.println("Enter the Designation");String design=sc.next();
    	 e.setAge(age);
    	 e.setDesignation(design);
    	 e.setId(id);
    	 e.setSalary(salary);
    	 e.setName(name);
    	 
    	
    	 session.save(e);
    	 tx.commit();
    	 System.out.println("Data Inserted");
    	 
    	 
     }
}
