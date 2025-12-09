package com;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

class Emp{
	static void Save() {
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
	static void Delete() {
		 Configuration cfg=new Configuration();
    	 cfg.configure("hibernate.cfg.xml");
    	 SessionFactory factory=cfg.buildSessionFactory();
    	 Session session=factory.openSession();
    	 Transaction tx=session.beginTransaction();
    	 Employee e=new Employee();
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter the ID to delete");
    	 int id=sc.nextInt();
    	 e.setId(id);
    	 session.delete(e);
    	 tx.commit();
    	 System.out.println("Data deleted succesfully");

		
	}
	static void Update() {
		 Configuration cfg=new Configuration();
    	 cfg.configure("hibernate.cfg.xml");
    	 SessionFactory factory=cfg.buildSessionFactory();
    	 Session session=factory.openSession();
    	 Transaction tx=session.beginTransaction();
    	 Employee e=new Employee();
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter the ID to update");
    	 int id =sc.nextInt();
    	 e.setId(id);
    	 System.out.println("Enter the salary");int salary=sc.nextInt();
    	 e.setSalary(salary);	
    	 session.update(e);
    	 tx.commit();
		
	}
	static void Display() {
		  Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
	        SessionFactory factory = cfg.buildSessionFactory();
	        Session session = factory.openSession();
	        Transaction tx = session.beginTransaction();
	        List<Employee> employees = session.createQuery("from Employee", Employee.class).list();

	        for (Employee e : employees) {
	            System.out.println("ID: " + e.getId() + ", Name: " + e.getName() 
	                               + ", Age: " + e.getAge() + ", Salary: " + e.getSalary()
	                               + ", Designation: " + e.getDesignation());
	        }

	        tx.commit();
	        session.close();
	        factory.close();
		
	}
	
}
public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		while(true) {
			System.out.println("Enter number to choose the operation");
			System.out.println("1.Create");
			System.out.println("2.Display");
			System.out.println("3.Delete");
			System.out.println("4.Update");
			System.out.println("5.Exit");
			Scanner sc=new Scanner(System.in);
			int choice=sc.nextInt();
			if(choice==1) {
				Emp.Save();
			}
			if(choice==2) {
				Emp.Display();
			}
			if(choice==3) {
				Emp.Delete();
			}
			if(choice==4) {
				Emp.Update();
			}
		}
	}

}
